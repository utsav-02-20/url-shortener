package com.utsav.urlshortener.limiter;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RateLimiterService {

    private static final String RATE_LIMIT_PREFIX = "rate_limit:";
    private final RedisTemplate<String, String> redisTemplate;

    public RateLimiterService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isRateLimited(String clientKey, int maxRequests, int windowSeconds) {
        if (clientKey == null || clientKey.trim().isEmpty()) {
            return false;
        }

        String key = RATE_LIMIT_PREFIX + clientKey;
        try {
            Long currentRequests = redisTemplate.opsForValue().increment(key);
            if (currentRequests != null && currentRequests == 1) {
                redisTemplate.expire(key, windowSeconds, TimeUnit.SECONDS);
            }
            return currentRequests != null && currentRequests > maxRequests;
        } catch (Exception e) {
            // Gracefully permit request if Redis rate limiter is down
            return false;
        }
    }
}
