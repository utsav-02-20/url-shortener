package com.utsav.urlshortener.repository;

import com.utsav.urlshortener.entity.ClickAnalytics;
import com.utsav.urlshortener.entity.ShortUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnalyticsRepository extends JpaRepository<ClickAnalytics, Long> {
    List<ClickAnalytics> findByShortUrlOrderByTimestampDesc(ShortUrl shortUrl);
    long countByShortUrl(ShortUrl shortUrl);
}
