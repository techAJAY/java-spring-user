package com.example.demo.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    //NOTE - 256-bit Base64 secret (DO NOT CHANGE once deployed)
    private static final String SECRET_KEY =
            "K1r4qQ6D8vYz9r6G9mKX0F8wP5xYwZc+8J8H0dGZ2vA=";

    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 10; // 10 hours

    //NOTE  - Correct & secure key creation (HS256 compliant)
    private static final SecretKey KEY =
            Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET_KEY));

    // ================= GENERATE TOKEN =================
    public String generateToken(Long userId, String username) {
        return Jwts.builder()
                .setSubject(username)
                .claim("userId", userId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    // ================= PARSE CLAIMS =================
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ================= EXTRACT DATA =================
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    public Long extractUserId(String token) {
        return Long.parseLong(getClaims(token).get("userId").toString());
    }

    // ================= VALIDATE TOKEN =================
    public boolean isTokenValid(String token, String username) {
        return extractUsername(token).equals(username)
                && getClaims(token).getExpiration().after(new Date());
    }
}
