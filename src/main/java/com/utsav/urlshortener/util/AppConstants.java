package com.utsav.urlshortener.util;

public final class AppConstants {

    private AppConstants() {
        // Private constructor to prevent instantiation
    }

    public static final String BASE_62_ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    public static final int BASE_62_BASE = BASE_62_ALPHABET.length();
    public static final String DEFAULT_HTTP_PROTOCOL = "http://";
    public static final String DEFAULT_HTTPS_PROTOCOL = "https://";
}
