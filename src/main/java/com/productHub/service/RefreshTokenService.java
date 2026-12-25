package com.productHub.service;

import com.productHub.entity.RefreshToken;
import com.productHub.entity.User;

public interface RefreshTokenService {

	RefreshToken createRefreshToken(User user, String token);
	RefreshToken verifyToken(String token);
	void revokeToken(RefreshToken refreshToken);
	void revokeAllUserTokens(User user);

//	void deleteByUser(User user);
}
