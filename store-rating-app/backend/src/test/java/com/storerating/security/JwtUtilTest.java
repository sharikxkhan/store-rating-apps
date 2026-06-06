package com.storerating.security;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("JwtUtil Tests")
class JwtUtilTest {

    private JwtUtil jwtUtil;
    private UserDetails testUser;
    private String testSecret;
    private long testExpiration;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        testSecret = "MyTestSecretKeyForJWTAuthenticationAndAuthorization1234567890";
        testExpiration = 3600000; // 1 hour
        if (jwtUtil != null) {
            ReflectionTestUtils.setField((Object) jwtUtil, "secret", testSecret);
            ReflectionTestUtils.setField((Object) jwtUtil, "expiration", testExpiration);
        }
        testUser = User.builder()
                .username("test@example.com")
                .password("password")
                .roles("USER")
                .build();
    }

    @Test
    @DisplayName("Should generate a valid JWT token")
    void testGenerateToken() {
        String token = jwtUtil.generateToken(testUser);
        assertNotNull(token);
        assertFalse(token.isEmpty());
        assertTrue(token.contains("."));
    }

    @Test
    @DisplayName("Should extract username from valid token")
    void testExtractUsername() {
        String token = jwtUtil.generateToken(testUser);
        String extractedUsername = jwtUtil.extractUsername(token);
        assertEquals("test@example.com", extractedUsername);
    }

    @Test
    @DisplayName("Should extract expiration date from token")
    void testExtractExpiration() {
        String token = jwtUtil.generateToken(testUser);
        Date expirationDate = jwtUtil.extractClaim(token, Claims::getExpiration);
        assertNotNull(expirationDate);
        assertTrue(expirationDate.after(new Date()));
    }

    @Test
    @DisplayName("Should validate token with matching username and valid expiration")
    void testValidateTokenSuccess() {
        String token = jwtUtil.generateToken(testUser);
        assertTrue(jwtUtil.validateToken(token, testUser));
    }

    @Test
    @DisplayName("Should reject token with mismatched username")
    void testValidateTokenWithDifferentUsername() {
        String token = jwtUtil.generateToken(testUser);
        UserDetails differentUser = User.builder()
                .username("different@example.com")
                .password("password")
                .roles("USER")
                .build();
        assertFalse(jwtUtil.validateToken(token, differentUser));
    }

    @Test
    @DisplayName("Should reject malformed token")
    void testValidateTokenWithMalformedToken() {
        String malformedToken = "invalid.token.here";
        assertFalse(jwtUtil.validateToken(malformedToken, testUser));
    }

    @Test
    @DisplayName("Should extract generic claim from token")
    void testExtractClaim() {
        String token = jwtUtil.generateToken(testUser);
        String username = jwtUtil.extractClaim(token, Claims::getSubject);
        assertEquals("test@example.com", username);
    }

    @Test
    @DisplayName("Should handle expired token validation gracefully")
    void testValidateExpiredToken() {
        ReflectionTestUtils.setField((Object) jwtUtil, "expiration", 1L); // 1 millisecond
        String token = jwtUtil.generateToken(testUser);
        // Wait to ensure token expires
        try {
            //noinspection all
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        assertFalse(jwtUtil.validateToken(token, testUser));
    }

    @Test
    @DisplayName("Token should contain issuer information")
    void testTokenContainsIssueDate() {
        String token = jwtUtil.generateToken(testUser);
        Date issuedAt = jwtUtil.extractClaim(token, Claims::getIssuedAt);
        assertNotNull(issuedAt);
        assertTrue(issuedAt.before(new Date()) || issuedAt.equals(new Date()));
    }
}
