package com.usermanagement.infrastructure.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class RedisTokenRepository {

    private final RedisService redisService;

    private static final long ACCESS_TOKEN_TTL_SECONDS = 15 * 60;       // 15 minutes
    private static final long REFRESH_TOKEN_TTL_SECONDS = 7 * 24 * 60 * 60; // 7 days

    // ------------------ Refresh Token ------------------

    public void saveRefreshToken(UUID userId, String refreshToken) {
        redisService.set(getRefreshTokenKey(userId), refreshToken, REFRESH_TOKEN_TTL_SECONDS);
    }

    public Optional<String> getRefreshToken(UUID userId) {
        return redisService.get(getRefreshTokenKey(userId)).map(Object::toString);
    }

    public void deleteRefreshToken(UUID userId) {
        redisService.delete(getRefreshTokenKey(userId));
    }

    private String getRefreshTokenKey(UUID userId) {
        return "auth:refresh:" + userId;
    }

    // ------------------ Access Token Blacklist ------------------

    public void blacklistToken(String accessToken, long ttlSeconds) {
        redisService.set(getBlacklistKey(accessToken), true, ttlSeconds);
    }

    public boolean isBlacklisted(String accessToken) {
        return redisService.exists(getBlacklistKey(accessToken));
    }

    private String getBlacklistKey(String accessToken) {
        return "auth:blacklist:" + accessToken;
    }

    // ------------------ Single Login Session ------------------

    public void saveUserSession(UUID userId, String accessToken) {
        redisService.set(getSessionKey(userId), accessToken, ACCESS_TOKEN_TTL_SECONDS);
    }

    public Optional<String> getUserSession(UUID userId) {
        return redisService.get(getSessionKey(userId)).map(Object::toString);
    }

    public boolean hasActiveSession(UUID userId) {
        return redisService.exists(getSessionKey(userId));
    }

    public void deleteUserSession(UUID userId) {
        redisService.delete(getSessionKey(userId));
    }

    private String getSessionKey(UUID userId) {
        return "auth:session:" + userId;
    }
}