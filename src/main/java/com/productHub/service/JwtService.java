package com.productHub.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
	
	String generateToken(String username);
//	String generateAccessToken(UserDetails userDetails);
	String generateRefreshToken(String username);
	String extractUsername(String token);
	boolean isTokenValid(String token, String username );
	boolean isRefreshTokenValid(String token, String username);

}
