package com.utsav.urlshortener.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "click_analytics")
public class ClickAnalytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "short_url_id", nullable = false)
    private ShortUrl shortUrl;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "referrer")
    private String referrer;

    @Column(name = "timestamp", nullable = false, updatable = false)
    private LocalDateTime timestamp;

    public ClickAnalytics() {
    }

    public ClickAnalytics(Long id, ShortUrl shortUrl, String ipAddress, String userAgent, String referrer, LocalDateTime timestamp) {
        this.id = id;
        this.shortUrl = shortUrl;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.referrer = referrer;
        this.timestamp = timestamp;
    }

    @PrePersist
    protected void onCreate() {
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ShortUrl getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(ShortUrl shortUrl) {
        this.shortUrl = shortUrl;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getReferrer() {
        return referrer;
    }

    public void setReferrer(String referrer) {
        this.referrer = referrer;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public static ClickAnalyticsBuilder builder() {
        return new ClickAnalyticsBuilder();
    }

    public static class ClickAnalyticsBuilder {
        private Long id;
        private ShortUrl shortUrl;
        private String ipAddress;
        private String userAgent;
        private String referrer;
        private LocalDateTime timestamp;

        public ClickAnalyticsBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ClickAnalyticsBuilder shortUrl(ShortUrl shortUrl) {
            this.shortUrl = shortUrl;
            return this;
        }

        public ClickAnalyticsBuilder ipAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }

        public ClickAnalyticsBuilder userAgent(String userAgent) {
            this.userAgent = userAgent;
            return this;
        }

        public ClickAnalyticsBuilder referrer(String referrer) {
            this.referrer = referrer;
            return this;
        }

        public ClickAnalyticsBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public ClickAnalytics build() {
            return new ClickAnalytics(id, shortUrl, ipAddress, userAgent, referrer, timestamp);
        }
    }
}
