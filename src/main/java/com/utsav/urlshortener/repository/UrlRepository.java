package com.utsav.urlshortener.repository;

import com.utsav.urlshortener.entity.ShortUrl;
import com.utsav.urlshortener.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<ShortUrl, Long> {
    Optional<ShortUrl> findByShortCode(String shortCode);
    Optional<ShortUrl> findByCustomAlias(String customAlias);
    
    @Query("SELECT s FROM ShortUrl s WHERE s.shortCode = :identifier OR s.customAlias = :identifier")
    Optional<ShortUrl> findByShortCodeOrCustomAlias(@Param("identifier") String identifier);
    
    boolean existsByShortCode(String shortCode);
    boolean existsByCustomAlias(String customAlias);
    List<ShortUrl> findByUser(User user);

    @Modifying
    @Query("UPDATE ShortUrl s SET s.clickCount = s.clickCount + 1 WHERE s.id = :id")
    void incrementClickCount(@Param("id") Long id);
}
