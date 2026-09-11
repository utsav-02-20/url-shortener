url-shortener/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── domain-name/
│   │   │               └── urlshortener/
│   │   │
│   │   │               ├── UrlShortenerApplication.java
│   │   │               │
│   │   │               ├── config/
│   │   │               │   ├── RedisConfig.java
│   │   │               │   ├── SecurityConfig.java
│   │   │               │   └── SwaggerConfig.java
│   │   │               │
│   │   │               ├── security/
│   │   │               │   ├── JwtAuthenticationFilter.java
│   │   │               │   ├── JwtService.java
│   │   │               │   ├── UserDetailsServiceImpl.java
│   │   │               │   └── SecurityConstants.java
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   ├── AuthController.java
│   │   │               │   ├── UrlController.java
│   │   │               │   └── AnalyticsController.java
│   │   │               │
│   │   │               ├── service/
│   │   │               │   ├── AuthService.java
│   │   │               │   ├── UrlService.java
│   │   │               │   ├── AnalyticsService.java
│   │   │               │   └── RedisCacheService.java
│   │   │               │
│   │   │               ├── repository/
│   │   │               │   ├── UserRepository.java
│   │   │               │   ├── UrlRepository.java
│   │   │               │   └── AnalyticsRepository.java
│   │   │               │
│   │   │               ├── entity/
│   │   │               │   ├── User.java
│   │   │               │   ├── ShortUrl.java
│   │   │               │   └── ClickAnalytics.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── auth/
│   │   │               │   │   ├── LoginRequest.java
│   │   │               │   │   ├── RegisterRequest.java
│   │   │               │   │   └── AuthResponse.java
│   │   │               │   │
│   │   │               │   ├── url/
│   │   │               │   │   ├── CreateUrlRequest.java
│   │   │               │   │   └── UrlResponse.java
│   │   │               │   │
│   │   │               │   └── analytics/
│   │   │               │       └── AnalyticsResponse.java
│   │   │               │
│   │   │               ├── exception/
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   ├── ResourceNotFoundException.java
│   │   │               │   └── DuplicateAliasException.java
│   │   │               │
│   │   │               ├── util/
│   │   │               │   ├── Base62Encoder.java
│   │   │               │   ├── UrlValidator.java
│   │   │               │   └── AppConstants.java
│   │   │               │
│   │   │               └── limiter/
│   │   │                   └── RateLimiterService.java
│   │   │
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       ├── application-prod.yml
│   │       └── data.sql (optional)
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── utsav/
│                   └── urlshortener/
│                       ├── controller/
│                       ├── service/
│                       └── repository/
│
├── docker/
│   ├── postgres/
│   │   └── init.sql
│   └── redis/
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── .env.example
├── .gitignore
└── README.md