package com.utsav.urlshortener.dto.url;

import jakarta.validation.constraints.NotBlank;

public class CreateUrlRequest {

    @NotBlank(message = "Original URL is required")
    private String originalUrl;

    private String customAlias;

    private Integer ttlDays;

    public CreateUrlRequest() {
    }

    public CreateUrlRequest(String originalUrl, String customAlias, Integer ttlDays) {
        this.originalUrl = originalUrl;
        this.customAlias = customAlias;
        this.ttlDays = ttlDays;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getCustomAlias() {
        return customAlias;
    }

    public void setCustomAlias(String customAlias) {
        this.customAlias = customAlias;
    }

    public Integer getTtlDays() {
        return ttlDays;
    }

    public void setTtlDays(Integer ttlDays) {
        this.ttlDays = ttlDays;
    }
}
