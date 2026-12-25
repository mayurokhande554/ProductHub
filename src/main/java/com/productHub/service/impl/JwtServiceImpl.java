package com.productHub.service.impl;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.productHub.service.JwtService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtServiceImpl implements JwtService{
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private long expiration;
	
	@Value("${jwt.refresh-expiration}")
	private long refreshExpiration;
	
	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}
	
	public String generateToken(String username) {
		Date now = new Date();	
		
		Date expiryDate = new Date(now.getTime() + expiration);
		
		return Jwts.builder()
				.subject(username)
				.issuedAt(now)
				.expiration(expiryDate)
				.signWith(getSigningKey())
				.compact();
	}
	
	
	public String extractUsername(String token) {
		       return extractClaims(token).getSubject();								
	}

	public boolean isTokenValid(String token, String username) {
		return username.equals(extractUsername(token))
				&& !extractClaims(token).getExpiration().before(new Date());
	}
	
	private Claims extractClaims(String token) {
		return Jwts.parser()
				.verifyWith(getSigningKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	@Override
	public String generateRefreshToken(String username) {

	    Date now = new Date();

	    Date expiryDate =
	            new Date(now.getTime() + refreshExpiration);

	    return Jwts.builder()
	            .subject(username)
	            .issuedAt(now)
	            .expiration(expiryDate)
	            .signWith(getSigningKey())
	            .compact();
	}
	
	@Override
	public boolean isRefreshTokenValid(String token,
	                                   String username) {

	    return username.equals(extractUsername(token))
	            && !extractClaims(token)
	            .getExpiration()
	            .before(new Date());
	}
}
