package com.examly.springapp.security;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    // Minimum 32 characters
    private static final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkey12";

    // Extract Username
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Extract Expiration
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Extract Single Claim
    public <T> T extractClaim(String token,
                              Function<Claims, T> claimsResolver) {

        final Claims claims = extractAllClaims(token);

        return claimsResolver.apply(claims);
    }

    // Generate Token
    public String generateToken(String username) {

        Map<String, Object> claims = new HashMap<>();

        return createToken(claims, username);

    }

    // Create Token
    private String createToken(Map<String, Object> claims,
                               String username) {

        return Jwts.builder()

                .setClaims(claims)

                .setSubject(username)

                .setIssuedAt(new Date(System.currentTimeMillis()))

                .setExpiration(
                        new Date(System.currentTimeMillis()
                                + 1000 * 60 * 60 * 24))

                .signWith(getSignKey(),
                        SignatureAlgorithm.HS256)

                .compact();

    }

    // Validate Token
    public boolean isTokenValid(String token,
                                String username) {

        final String user = extractUsername(token);

        return user.equals(username)
                && !isTokenExpired(token);

    }

    // Check Expired
    private boolean isTokenExpired(String token) {

        return extractExpiration(token)
                .before(new Date());

    }

    // Secret Key
    private Key getSignKey() {

        byte[] keyBytes =
                Decoders.BASE64.decode(
                        java.util.Base64.getEncoder()
                                .encodeToString(
                                        SECRET_KEY.getBytes()));

        return Keys.hmacShaKeyFor(keyBytes);

    }

    // Extract Claims
    private Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(getSignKey())

                .build()

                .parseClaimsJws(token)

                .getBody();

    }

}