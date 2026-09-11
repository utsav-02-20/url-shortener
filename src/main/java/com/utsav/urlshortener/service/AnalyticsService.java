package com.utsav.urlshortener.service;

import com.utsav.urlshortener.dto.analytics.AnalyticsResponse;
import com.utsav.urlshortener.entity.ClickAnalytics;
import com.utsav.urlshortener.entity.ShortUrl;
import com.utsav.urlshortener.exception.ResourceNotFoundException;
import com.utsav.urlshortener.repository.AnalyticsRepository;
import com.utsav.urlshortener.repository.UrlRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final AnalyticsRepository analyticsRepository;
    private final UrlRepository urlRepository;

    public AnalyticsService(AnalyticsRepository analyticsRepository, UrlRepository urlRepository) {
        this.analyticsRepository = analyticsRepository;
        this.urlRepository = urlRepository;
    }

    @Async
    @Transactional
    public void recordClick(String identifier, String ipAddress, String userAgent, String referrer) {
        urlRepository.findByShortCodeOrCustomAlias(identifier).ifPresent(shortUrl -> {
            ClickAnalytics clickAnalytics = ClickAnalytics.builder()
                    .shortUrl(shortUrl)
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .referrer(referrer)
                    .build();
            analyticsRepository.save(clickAnalytics);
        });
    }

    @Transactional(readOnly = true)
    public AnalyticsResponse getAnalytics(String identifier) {
        ShortUrl shortUrl = urlRepository.findByShortCodeOrCustomAlias(identifier)
                .orElseThrow(() -> new ResourceNotFoundException("Short URL not found for identifier: " + identifier));

        List<ClickAnalytics> clickList = analyticsRepository.findByShortUrlOrderByTimestampDesc(shortUrl);

        List<AnalyticsResponse.ClickLog> clickLogs = clickList.stream()
                .map(c -> new AnalyticsResponse.ClickLog(c.getIpAddress(), c.getUserAgent(), c.getReferrer(), c.getTimestamp()))
                .collect(Collectors.toList());

        String activeCode = (shortUrl.getCustomAlias() != null && !shortUrl.getCustomAlias().isEmpty())
                ? shortUrl.getCustomAlias()
                : shortUrl.getShortCode();

        return new AnalyticsResponse(activeCode, shortUrl.getOriginalUrl(), shortUrl.getClickCount(), clickLogs);
    }
}
