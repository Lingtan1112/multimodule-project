package com.vexta.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;


public class JwtUtil {

    // In production, load this from an environment variable or Vault
    private static final String SECRET = "mysecretkeymysecretkeymysecretkey123456";
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    // 1 Hour in milliseconds
    public static final long EXPIRATION_TIME = 3600000;

    /**
     * Generates a token with a subject (username).
     */
    public static String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(KEY)
                .compact();
    }

    /**
     * Validates the token integrity and expiration.
     */
    public static boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (ExpiredJwtException e) {
//            log.error("JWT token is expired: {}", e.getMessage());
        } catch (MalformedJwtException e) {
//            log.error("Invalid JWT token: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
//            log.error("JWT token is unsupported: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
//            log.error("JWT claims string is empty: {}", e.getMessage());
        } catch (Exception e) {
//            log.error("JWT validation failed: {}", e.getMessage());
        }
        return false;
    }

    /**
     * Extracts the username (subject) from the token.
     */
    public static String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Generic method to extract any claim.
     */
    public static <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = parseClaims(token).getPayload();
        return claimsResolver.apply(claims);
    }

    /**
     * Internal helper to parse the JWT string.
     */
    private static Jws<Claims> parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(cleanToken(token));
    }

    /**
     * Ensures the token is stripped of the "Bearer " prefix if present.
     */
    private static String cleanToken(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            return token.substring(7);
        }
        return token;
    }

    public static long getExpirationTime() {
        return EXPIRATION_TIME;
    }

}