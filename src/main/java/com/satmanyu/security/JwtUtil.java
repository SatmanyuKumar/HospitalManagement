package com.satmanyu.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000;
	private final SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
	
	public String generateToken(String email,String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }
	
	
	 public String extractEmail(String token) {
	        return Jwts.parser()
	                .verifyWith(key)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload()
	                .getSubject();
	    }
	 public String extractRole(String token) {
		    return Jwts.parser()
		            .verifyWith(key)
		            .build()
		            .parseSignedClaims(token)
		            .getPayload()
		            .get("role", String.class);
		}

	
	

}
