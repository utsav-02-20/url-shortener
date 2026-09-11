package com.utsav.urlshortener.util;

import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;

@Component
public class UrlValidator {

    public boolean isValidUrl(String urlString) {
        if (urlString == null || urlString.trim().isEmpty()) {
            return false;
        }

        String urlToValidate = urlString.trim();
        if (!urlToValidate.startsWith("http://") && !urlToValidate.startsWith("https://")) {
            urlToValidate = "https://" + urlToValidate;
        }

        try {
            URL url = new URL(urlToValidate);
            url.toURI();
            return true;
        } catch (MalformedURLException | URISyntaxException e) {
            return false;
        }
    }

    public String normalizeUrl(String urlString) {
        if (urlString == null) {
            return null;
        }
        String trimmed = urlString.trim();
        if (!trimmed.startsWith("http://") && !trimmed.startsWith("https://")) {
            return "https://" + trimmed;
        }
        return trimmed;
    }
}
