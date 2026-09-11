package com.utsav.urlshortener.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "short_urls", indexes = {
        @Index(name = "idx_short_code", columnList = "short_code"),
        @Index(name = "idx_custom_alias", columnList = "custom_alias")
})
public class ShortUrl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_url", nullable = false, columnDefinition = "TEXT")
    private String originalUrl;

    @Column(name = "short_code", nullable = false, unique = true, length = 50)
    private String shortCode;

    @Column(name = "custom_alias", unique = true, length = 50)
    private String customAlias;

    @Column(name = "click_count", nullable = false)
    private long clickCount = 0L;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public ShortUrl() {
    }

    public ShortUrl(Long id, String originalUrl, String shortCode, String customAlias, long clickCount, LocalDateTime expiresAt, LocalDateTime createdAt, User user) {
        this.id = id;
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.customAlias = customAlias;
        this.clickCount = clickCount;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.user = user;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public static ShortUrlBuilder builder() {
        return new ShortUrlBuilder();
    }

    public static class ShortUrlBuilder {
        private Long id;
        private String originalUrl;
        private String shortCode;
        private String customAlias;
        private long clickCount = 0L;
        private LocalDateTime expiresAt;
        private LocalDateTime createdAt;
        private User user;

        public ShortUrlBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ShortUrlBuilder originalUrl(String originalUrl) {
            this.originalUrl = originalUrl;
            return this;
        }

        public ShortUrlBuilder shortCode(String shortCode) {
            this.shortCode = shortCode;
            return this;
        }

        public ShortUrlBuilder customAlias(String customAlias) {
            this.customAlias = customAlias;
            return this;
        }

        public ShortUrlBuilder clickCount(long clickCount) {
            this.clickCount = clickCount;
            return this;
        }

        public ShortUrlBuilder expiresAt(LocalDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public ShortUrlBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public ShortUrlBuilder user(User user) {
            this.user = user;
            return this;
        }

        public ShortUrl build() {
            return new ShortUrl(id, originalUrl, shortCode, customAlias, clickCount, expiresAt, createdAt, user);
        }
    }
}
