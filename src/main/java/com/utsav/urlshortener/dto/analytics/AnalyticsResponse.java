package com.utsav.urlshortener.dto.analytics;

import java.time.LocalDateTime;
import java.util.List;

public class AnalyticsResponse {

    private String shortCode;
    private String originalUrl;
    private long totalClicks;
    private List<ClickLog> clickLogs;

    public AnalyticsResponse() {
    }

    public AnalyticsResponse(String shortCode, String originalUrl, long totalClicks, List<ClickLog> clickLogs) {
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
        this.totalClicks = totalClicks;
        this.clickLogs = clickLogs;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public long getTotalClicks() {
        return totalClicks;
    }

    public void setTotalClicks(long totalClicks) {
        this.totalClicks = totalClicks;
    }

    public List<ClickLog> getClickLogs() {
        return clickLogs;
    }

    public void setClickLogs(List<ClickLog> clickLogs) {
        this.clickLogs = clickLogs;
    }

    public static class ClickLog {
        private String ipAddress;
        private String userAgent;
        private String referrer;
        private LocalDateTime timestamp;

        public ClickLog() {
        }

        public ClickLog(String ipAddress, String userAgent, String referrer, LocalDateTime timestamp) {
            this.ipAddress = ipAddress;
            this.userAgent = userAgent;
            this.referrer = referrer;
            this.timestamp = timestamp;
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
    }
}
