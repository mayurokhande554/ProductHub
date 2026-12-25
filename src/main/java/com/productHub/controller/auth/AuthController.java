package com.productHub.controller.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productHub.dto.request.LoginRequest;
import com.productHub.dto.request.LogoutRequest;
import com.productHub.dto.request.RefreshTokenRequest;
import com.productHub.dto.request.SignupRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {

	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	@PostMapping("/signup")
	public ResponseEntity<ApiResponse<?>> signUp(
			@Valid @RequestBody	SignupRequest request)	{
		return ResponseEntity.ok(authService.signup(request));
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<?>> login(
			@Valid @RequestBody LoginRequest request){
		return ResponseEntity.ok(authService.login(request));
	}
	
	@PostMapping("/refresh")
	public ResponseEntity<ApiResponse<?>> refreshToken(
	        @Valid @RequestBody RefreshTokenRequest request) {

	    return ResponseEntity.ok(authService.refreshToken(request));
	}
	
	@PostMapping("/logout")
	public ResponseEntity<ApiResponse<?>> logout(
	        @Valid @RequestBody LogoutRequest request) {

	    return ResponseEntity.ok(authService.logout(request));
	}
	
}
