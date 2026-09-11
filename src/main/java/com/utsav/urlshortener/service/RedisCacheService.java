package com.utsav.urlshortener.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisCacheService {

    private static final String URL_KEY_PREFIX = "url:";
    private final RedisTemplate<String, String> redisTemplate;

    public RedisCacheService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void cacheUrl(String identifier, String originalUrl, long ttlSeconds) {
        if (identifier != null && originalUrl != null) {
            String key = URL_KEY_PREFIX + identifier;
            try {
                if (ttlSeconds > 0) {
                    redisTemplate.opsForValue().set(key, originalUrl, ttlSeconds, TimeUnit.SECONDS);
                } else {
                    redisTemplate.opsForValue().set(key, originalUrl);
                }
            } catch (Exception ignored) {
                // Graceful fallback if Redis is down
            }
        }
    }

    public String getCachedUrl(String identifier) {
        if (identifier == null) {
            return null;
        }
        try {
            return redisTemplate.opsForValue().get(URL_KEY_PREFIX + identifier);
        } catch (Exception e) {
            // Graceful fallback if Redis is temporarily unreachable
            return null;
        }
    }

    public void evictUrl(String identifier) {
        if (identifier != null) {
            try {
                redisTemplate.delete(URL_KEY_PREFIX + identifier);
            } catch (Exception ignored) {
            }
        }
    }
}
