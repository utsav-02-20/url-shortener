package com.utsav.urlshortener.service;

import com.utsav.urlshortener.dto.url.CreateUrlRequest;
import com.utsav.urlshortener.dto.url.UrlResponse;
import com.utsav.urlshortener.entity.ShortUrl;
import com.utsav.urlshortener.entity.User;
import com.utsav.urlshortener.exception.DuplicateAliasException;
import com.utsav.urlshortener.exception.ResourceNotFoundException;
import com.utsav.urlshortener.repository.UrlRepository;
import com.utsav.urlshortener.util.Base62Encoder;
import com.utsav.urlshortener.util.UrlValidator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final Base62Encoder base62Encoder;
    private final UrlValidator urlValidator;
    private final RedisCacheService redisCacheService;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    @Value("${app.shortener.default-ttl-days:30}")
    private int defaultTtlDays;

    public UrlService(UrlRepository urlRepository, Base62Encoder base62Encoder, UrlValidator urlValidator, RedisCacheService redisCacheService) {
        this.urlRepository = urlRepository;
        this.base62Encoder = base62Encoder;
        this.urlValidator = urlValidator;
        this.redisCacheService = redisCacheService;
    }

    @Transactional
    public UrlResponse shortenUrl(CreateUrlRequest request, User user) {
        if (!urlValidator.isValidUrl(request.getOriginalUrl())) {
            throw new IllegalArgumentException("Invalid URL format: " + request.getOriginalUrl());
        }

        String normalizedUrl = urlValidator.normalizeUrl(request.getOriginalUrl());

        if (request.getCustomAlias() != null && !request.getCustomAlias().trim().isEmpty()) {
            String alias = request.getCustomAlias().trim();
            if (urlRepository.existsByCustomAlias(alias) || urlRepository.existsByShortCode(alias)) {
                throw new DuplicateAliasException("Custom alias '" + alias + "' is already in use.");
            }
        }

        int ttlDays = (request.getTtlDays() != null && request.getTtlDays() > 0)
                ? request.getTtlDays()
                : defaultTtlDays;

        LocalDateTime expiresAt = LocalDateTime.now().plusDays(ttlDays);

        ShortUrl shortUrlEntity = ShortUrl.builder()
                .originalUrl(normalizedUrl)
                .shortCode("temp_" + UUID.randomUUID().toString().substring(0, 8))
                .customAlias(request.getCustomAlias() != null ? request.getCustomAlias().trim() : null)
                .expiresAt(expiresAt)
                .user(user)
                .build();

        ShortUrl savedEntity = urlRepository.save(shortUrlEntity);

        String generatedShortCode = request.getCustomAlias() != null && !request.getCustomAlias().trim().isEmpty()
                ? request.getCustomAlias().trim()
                : base62Encoder.encode(savedEntity.getId());

        savedEntity.setShortCode(generatedShortCode);
        urlRepository.save(savedEntity);

        long ttlSeconds = Duration.between(LocalDateTime.now(), expiresAt).getSeconds();
        redisCacheService.cacheUrl(generatedShortCode, normalizedUrl, ttlSeconds);

        return mapToResponse(savedEntity);
    }

    @Transactional
    public String getOriginalUrl(String identifier) {
        // Fast path: Check Redis cache
        String cachedUrl = redisCacheService.getCachedUrl(identifier);
        if (cachedUrl != null) {
            urlRepository.findByShortCodeOrCustomAlias(identifier)
                    .ifPresent(shortUrl -> urlRepository.incrementClickCount(shortUrl.getId()));
            return cachedUrl;
        }

        // Database lookup on cache miss
        ShortUrl shortUrl = urlRepository.findByShortCodeOrCustomAlias(identifier)
                .orElseThrow(() -> new ResourceNotFoundException("Short URL not found for identifier: " + identifier));

        if (shortUrl.getExpiresAt() != null && shortUrl.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ResourceNotFoundException("Short URL has expired for identifier: " + identifier);
        }

        urlRepository.incrementClickCount(shortUrl.getId());

        long ttlSeconds = shortUrl.getExpiresAt() != null
                ? Duration.between(LocalDateTime.now(), shortUrl.getExpiresAt()).getSeconds()
                : 86400L;

        redisCacheService.cacheUrl(identifier, shortUrl.getOriginalUrl(), Math.max(ttlSeconds, 60));

        return shortUrl.getOriginalUrl();
    }

    @Transactional(readOnly = true)
    public List<UrlResponse> getUserUrls(User user) {
        return urlRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UrlResponse mapToResponse(ShortUrl entity) {
        String activeCode = (entity.getCustomAlias() != null && !entity.getCustomAlias().isEmpty())
                ? entity.getCustomAlias()
                : entity.getShortCode();

        String fullShortUrl = baseUrl + "/" + activeCode;

        return UrlResponse.builder()
                .id(entity.getId())
                .originalUrl(entity.getOriginalUrl())
                .shortUrl(fullShortUrl)
                .shortCode(entity.getShortCode())
                .customAlias(entity.getCustomAlias())
                .clickCount(entity.getClickCount())
                .expiresAt(entity.getExpiresAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
