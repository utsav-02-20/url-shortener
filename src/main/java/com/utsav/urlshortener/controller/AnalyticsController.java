package com.utsav.urlshortener.controller;

import com.utsav.urlshortener.dto.analytics.AnalyticsResponse;
import com.utsav.urlshortener.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/{identifier}")
    public ResponseEntity<AnalyticsResponse> getAnalytics(@PathVariable String identifier) {
        AnalyticsResponse response = analyticsService.getAnalytics(identifier);
        return ResponseEntity.ok(response);
    }
}
