package com.citasconsultorio.backend.Security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    private static final String SECRET_KEY="zxcvbnmzxcvbnmzxcvbnmzxcvbnmzxcvbnm";

    private SecretKey getKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generatedToken(String email, String rol){  
        return Jwts.builder()
        .subject(email)
        .claim("rol", rol)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
        .signWith(getKey())
        .compact();
    }

    public String extractEmail(String token){
        return Jwts.parser().verifyWith(getKey()).build()
        .parseSignedClaims(token).getPayload().getSubject();
    }

    public String extractRol(String token){
        return Jwts.parser().verifyWith(getKey()).build()
        .parseSignedClaims(token).getPayload().get("rol", String.class);
    }

    public Boolean validateToken(String token, String email){
        return Jwts.parser().verifyWith(getKey()).build()
        .parseSignedClaims(token).getPayload().getSubject().equals(email);
    }
}