package com.utsav.urlshortener.service;

import com.utsav.urlshortener.dto.url.CreateUrlRequest;
import com.utsav.urlshortener.dto.url.UrlResponse;
import com.utsav.urlshortener.entity.ShortUrl;
import com.utsav.urlshortener.exception.DuplicateAliasException;
import com.utsav.urlshortener.exception.ResourceNotFoundException;
import com.utsav.urlshortener.repository.UrlRepository;
import com.utsav.urlshortener.util.Base62Encoder;
import com.utsav.urlshortener.util.UrlValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UrlServiceTest {

    @Mock
    private UrlRepository urlRepository;

    @Mock
    private Base62Encoder base62Encoder;

    @Mock
    private UrlValidator urlValidator;

    @Mock
    private RedisCacheService redisCacheService;

    @InjectMocks
    private UrlService urlService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void testShortenUrlSuccess() {
        CreateUrlRequest request = new CreateUrlRequest("https://example.com", null, 30);
        when(urlValidator.isValidUrl("https://example.com")).thenReturn(true);
        when(urlValidator.normalizeUrl("https://example.com")).thenReturn("https://example.com");

        ShortUrl savedEntity = ShortUrl.builder()
                .id(1L)
                .originalUrl("https://example.com")
                .shortCode("temp_code")
                .createdAt(LocalDateTime.now())
                .build();

        when(urlRepository.save(any(ShortUrl.class))).thenReturn(savedEntity);
        when(base62Encoder.encode(1L)).thenReturn("b");

        UrlResponse response = urlService.shortenUrl(request, null);

        assertNotNull(response);
        assertEquals("https://example.com", response.getOriginalUrl());
        verify(redisCacheService, times(1)).cacheUrl(eq("b"), eq("https://example.com"), anyLong());
    }

    @Test
    void testShortenUrlDuplicateCustomAliasThrowsException() {
        CreateUrlRequest request = new CreateUrlRequest("https://example.com", "custom123", 30);
        when(urlValidator.isValidUrl("https://example.com")).thenReturn(true);
        when(urlValidator.normalizeUrl("https://example.com")).thenReturn("https://example.com");
        when(urlRepository.existsByCustomAlias("custom123")).thenReturn(true);

        assertThrows(DuplicateAliasException.class, () -> urlService.shortenUrl(request, null));
    }

    @Test
    void testGetOriginalUrlCacheHit() {
        when(redisCacheService.getCachedUrl("shortCode1")).thenReturn("https://example.com");

        String originalUrl = urlService.getOriginalUrl("shortCode1");
        assertEquals("https://example.com", originalUrl);
    }

    @Test
    void testGetOriginalUrlNotFoundThrowsException() {
        when(redisCacheService.getCachedUrl("unknown")).thenReturn(null);
        when(urlRepository.findByShortCodeOrCustomAlias("unknown")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> urlService.getOriginalUrl("unknown"));
    }
}
