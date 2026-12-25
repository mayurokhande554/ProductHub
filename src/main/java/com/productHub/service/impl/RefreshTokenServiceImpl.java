package com.productHub.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.productHub.entity.RefreshToken;
import com.productHub.entity.User;
import com.productHub.exception.ResourceNotFoundException;
import com.productHub.repository.RefreshTokenRepository;
import com.productHub.service.RefreshTokenService;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {
	
	private final JwtServiceImpl jwtService;
	
	@Value("${jwt.refresh-expiration}")
	private long refreshExpiration;
	
	private final RefreshTokenRepository refreshTokenRepository;

	public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository, JwtServiceImpl jwtService) {
	    this.refreshTokenRepository = refreshTokenRepository;
	    this.jwtService = jwtService;
	}

	@Override
	public RefreshToken createRefreshToken(User user,
	                                       String token) {

	    RefreshToken refreshToken = new RefreshToken();

	    refreshToken.setUser(user);

	    refreshToken.setToken(token);

	    refreshToken.setExpiryDate(
	    	    LocalDateTime.now()
	    	        .plusSeconds(refreshExpiration / 1000)
	    	);

	    refreshToken.setRevoked(false);

	    return refreshTokenRepository.save(refreshToken);

	}
	
	
	@Override
	public RefreshToken verifyToken(String token) {

	    RefreshToken refreshToken = refreshTokenRepository
	            .findByToken(token)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Refresh token not found"));

	    if (Boolean.TRUE.equals(refreshToken.getRevoked())) {
	        throw new RuntimeException("Refresh token has been revoked");
	    }

	    if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {
	        throw new RuntimeException("Refresh token has expired");
	    }

	    if (!jwtService.isRefreshTokenValid(
	            token,
	            refreshToken.getUser().getEmail())) {

	        throw new RuntimeException("Invalid refresh token");
	    }

	    return refreshToken;
	}
	
	@Override
	public void revokeToken(RefreshToken refreshToken) {

	    refreshToken.setRevoked(true);

	    refreshToken.setRevokedAt(LocalDateTime.now());

	    refreshTokenRepository.save(refreshToken);
	}
	
	@Override
	public void revokeAllUserTokens(User user) {

	    List<RefreshToken> tokens =
	            refreshTokenRepository.findByUserAndRevokedFalse(user);

	    for (RefreshToken token : tokens) {

	        token.setRevoked(true);
	        token.setRevokedAt(LocalDateTime.now());

	    }

	    refreshTokenRepository.saveAll(tokens);
	}
}
