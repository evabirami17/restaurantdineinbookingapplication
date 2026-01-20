package com.restaurant.config;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component

public class JwtUtil {

    //Must be at least 32 characters for HS256

    private static final String SECRET =
            "restaurant-jwt-secret-key-1234567890";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }

    }public String refreshToken(String token) {
    	   Claims claims = Jwts.parserBuilder()
    	           .setSigningKey(getSigningKey())
    	           .build()
    	           .parseClaimsJws(token)
    	           .getBody();
    	   String username = claims.getSubject();
    	   return generateToken(username);
    	}
    

}
 