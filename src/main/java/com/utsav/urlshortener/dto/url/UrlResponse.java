package com.utsav.urlshortener.dto.url;

import java.time.LocalDateTime;

public class UrlResponse {

    private Long id;
    private String originalUrl;
    private String shortUrl;
    private String shortCode;
    private String customAlias;
    private long clickCount;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;

    public UrlResponse() {
    }

    public UrlResponse(Long id, String originalUrl, String shortUrl, String shortCode, String customAlias, long clickCount, LocalDateTime expiresAt, LocalDateTime createdAt) {
        this.id = id;
        this.originalUrl = originalUrl;
        this.shortUrl = shortUrl;
        this.shortCode = shortCode;
        this.customAlias = customAlias;
        this.clickCount = clickCount;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getCustomAlias() {
        return customAlias;
    }

    public void setCustomAlias(String customAlias) {
        this.customAlias = customAlias;
    }

    public long getClickCount() {
        return clickCount;
    }

    public void setClickCount(long clickCount) {
        this.clickCount = clickCount;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static UrlResponseBuilder builder() {
        return new UrlResponseBuilder();
    }

    public static class UrlResponseBuilder {
        private Long id;
        private String originalUrl;
        private String shortUrl;
        private String shortCode;
        private String customAlias;
        private long clickCount;
        private LocalDateTime expiresAt;
        private LocalDateTime createdAt;

        public UrlResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public UrlResponseBuilder originalUrl(String originalUrl) {
            this.originalUrl = originalUrl;
            return this;
        }

        public UrlResponseBuilder shortUrl(String shortUrl) {
            this.shortUrl = shortUrl;
            return this;
        }

        public UrlResponseBuilder shortCode(String shortCode) {
            this.shortCode = shortCode;
            return this;
        }

        public UrlResponseBuilder customAlias(String customAlias) {
            this.customAlias = customAlias;
            return this;
        }

        public UrlResponseBuilder clickCount(long clickCount) {
            this.clickCount = clickCount;
            return this;
        }

        public UrlResponseBuilder expiresAt(LocalDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public UrlResponseBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public UrlResponse build() {
            return new UrlResponse(id, originalUrl, shortUrl, shortCode, customAlias, clickCount, expiresAt, createdAt);
        }
    }
}
