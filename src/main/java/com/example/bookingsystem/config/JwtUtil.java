package com.example.bookingsystem.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

/**
 * Utility class for generating and validating JWT tokens.
 * Uses HS256 algorithm and a generated secret key.
 */
public class JwtUtil {
    // Secret key for signing JWT tokens (should be kept safe in production)
    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Token expiration time (1 hour in milliseconds)
    private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour

    /**
     * Generates a JWT token for the given subject (e.g., username or role).
     * @param subject the subject to include in the token
     * @return a signed JWT token string
     */
    public static String generateToken(String subject) {
        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key)
                .compact();
    }

    /**
     * Validates the JWT token and returns the subject if valid.
     * Throws an exception if the token is invalid or expired.
     * @param token the JWT token string
     * @return the subject contained in the token
     */
    public static String validateToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key) // Set the signing key for validation
                .build()
                .parseClaimsJws(token)// Parse and validate the token
                .getBody()
                .getSubject();// Return the subject (e.g., "admin")
    }
}
