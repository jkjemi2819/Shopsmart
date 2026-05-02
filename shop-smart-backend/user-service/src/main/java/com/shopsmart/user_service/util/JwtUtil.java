package com.shopsmart.user_service.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // ✅ 256-bit secure key
    private static final String SECRET =
            "mysecretkeymysecretkeymysecretkey12345";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour

    // ✅ GENERATE TOKEN
    public String generateToken(String email, String role){

        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ EXTRACT EMAIL
    public String extractEmail(String token){
        return extractAllClaims(token).getSubject();
    }

    // ✅ EXTRACT ROLE
    public String extractRole(String token){
        return extractAllClaims(token).get("role", String.class);
    }

    // ✅ VALIDATE TOKEN
    public boolean isTokenValid(String token){
        try{
            extractAllClaims(token);
            return true;
        }catch (ExpiredJwtException e){
            System.out.println("Token expired");
        }catch (UnsupportedJwtException e){
            System.out.println("Unsupported token");
        }catch (MalformedJwtException e){
            System.out.println("Malformed token");
        }catch (SignatureException e){
            System.out.println("Invalid signature");
        }catch (IllegalArgumentException e){
            System.out.println("Empty token");
        }
        return false;
    }

    // ✅ COMMON METHOD
    private Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}