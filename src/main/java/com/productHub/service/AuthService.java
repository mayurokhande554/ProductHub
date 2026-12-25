package com.productHub.service;

import com.productHub.dto.request.LoginRequest;
import com.productHub.dto.request.LogoutRequest;
import com.productHub.dto.request.RefreshTokenRequest;
import com.productHub.dto.request.SignupRequest;
import com.productHub.dto.response.ApiResponse;

public interface AuthService {

	ApiResponse<?> signup(SignupRequest request);
	
	ApiResponse<?> login (LoginRequest request);
	
	ApiResponse<?> refreshToken(RefreshTokenRequest request);
	
	ApiResponse<?> logout(LogoutRequest request);
}
