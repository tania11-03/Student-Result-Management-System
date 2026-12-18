package com.studentresult.student_result_management.service;



import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

    @Service
    public class JWTService {
@Value("${jwt.secret}")
       private String SECRET;
        private SecretKey getSigningKey() {
            return Keys.hmacShaKeyFor(
                    SECRET.getBytes(StandardCharsets.UTF_8)
            );
        }

        public String generateToken(String username) {

            return Jwts.builder()
                    .subject(username)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + 86400000))
                    .signWith(getSigningKey())
                    .compact();
        }

        public String extractUsername(String token) {

            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        }

        public boolean isTokenValid(String token, String username) {
            return extractUsername(token).equals(username);
        }
    }

