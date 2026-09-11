package com.utsav.urlshortener.controller;

import com.utsav.urlshortener.dto.url.CreateUrlRequest;
import com.utsav.urlshortener.dto.url.UrlResponse;
import com.utsav.urlshortener.service.AnalyticsService;
import com.utsav.urlshortener.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlService urlService;
    private final AnalyticsService analyticsService;

    public UrlController(UrlService urlService, AnalyticsService analyticsService) {
        this.urlService = urlService;
        this.analyticsService = analyticsService;
    }

    @PostMapping("/api/v1/urls/shorten")
    public ResponseEntity<UrlResponse> shortenUrl(@Valid @RequestBody CreateUrlRequest request) {
        UrlResponse response = urlService.shortenUrl(request, null);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{identifier}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String identifier, HttpServletRequest httpRequest) {
        String originalUrl = urlService.getOriginalUrl(identifier);

        String ipAddress = getClientIp(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");
        String referrer = httpRequest.getHeader("Referer");

        // Asynchronous telemetry logging (non-blocking)
        analyticsService.recordClick(identifier, ipAddress, userAgent, referrer);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(originalUrl));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
