package com.paypal.user_service.util;

import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

    private static final String SECRET = "secreet14235secreyt432";

    private Key getSignInKey( ){
        return Keys.hmacShaKeyFor( SECRET.getBytes());

    }
    public String extractEmail( String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken( String token , String username){
        try {
            extractEmail(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public String extractUsername( String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    public String extractRole(String token) {
        return (String) Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role");
    }

    public String generateToken (Map<String, Object> claims , String email){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+ 86400000))
                .signWith(getSignInKey(), SignatureAlgorithm.ES256)
                .compact();

    }
}
