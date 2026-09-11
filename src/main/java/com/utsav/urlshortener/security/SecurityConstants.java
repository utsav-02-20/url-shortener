package com.utsav.urlshortener.security;

public final class SecurityConstants {

    private SecurityConstants() {
    }

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";
    public static final long DEFAULT_TOKEN_EXPIRATION_MS = 86400000L; // 24 Hours
}
