package com.productHub.service.impl;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.productHub.constant.Role;
import com.productHub.dto.request.LoginRequest;
import com.productHub.dto.request.LogoutRequest;
import com.productHub.dto.request.RefreshTokenRequest;
import com.productHub.dto.request.SignupRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.dto.response.AuthResponse;
import com.productHub.entity.RefreshToken;
import com.productHub.entity.User;
import com.productHub.exception.InvalidCredentialsException;
import com.productHub.exception.ResourceAlreadyExistsException;
import com.productHub.exception.ResourceNotFoundException;
import com.productHub.service.AuthService;
import com.productHub.service.JwtService;
import com.productHub.service.RefreshTokenService;
import com.productHub.service.UserService;

@Service
public class AuthServiceImpl implements AuthService {

	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final RefreshTokenService refreshTokenService;

	public AuthServiceImpl(UserService userService,PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager,JwtService jwtService,RefreshTokenService refreshTokenService) {
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService=jwtService;
		this.refreshTokenService = refreshTokenService;
		
	}

	@Override
	public ApiResponse<?> signup(SignupRequest request) {
		if (userService.existsByEmail(request.getEmail())) {
			throw new ResourceAlreadyExistsException("Email already exists");
		}
		
		User user = new User();

		user.setName(request.getName());
		user.setEmail(request.getEmail());
//		user.setPassword(request.getPassword());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(Role.USER);
		user.setStatus(true);		

		userService.save(user);

		return new ApiResponse<>(true, "User registered successfully ", null);

	}

	@Override
	public ApiResponse<?> login(LoginRequest request) {
		
		   try {

		        authenticationManager.authenticate(
		                new UsernamePasswordAuthenticationToken(
		                        request.getEmail(),
		                        request.getPassword()));

		    } catch (AuthenticationException ex) {

		        throw new InvalidCredentialsException(
		                "Invalid email or password");

		    }

		
		User user = userService.findByEmail(request.getEmail())
		        .orElseThrow(() ->
		                new ResourceNotFoundException("User not found"));
		
		refreshTokenService.revokeAllUserTokens(user);
		
		String accessToken =jwtService.generateToken(user.getEmail());

//		User user = userService.findByEmail(request.getEmail())
//		        .orElseThrow(() ->
//		            new ResourceNotFoundException("Invalid email or password"));
//			
//		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//			 throw new ResourceNotFoundException("Invalid email or password");
//		}
		
		String refreshToken = jwtService.generateRefreshToken(user.getEmail());
		
		refreshTokenService.createRefreshToken(user,refreshToken);
		
		AuthResponse authResponse = new AuthResponse(accessToken,refreshToken);

		return new ApiResponse<>(true, "Login Successful", authResponse);

	}
	
	@Override
	public ApiResponse<?> refreshToken(RefreshTokenRequest request) {

	    RefreshToken storedToken =
	            refreshTokenService.verifyToken(
	                    request.getRefreshToken());

	    User user = storedToken.getUser();

	    // Revoke old refresh token
	    refreshTokenService.revokeToken(storedToken);

	    // Generate new tokens
	    String accessToken =
	            jwtService.generateToken(user.getEmail());

	    String refreshToken =
	            jwtService.generateRefreshToken(user.getEmail());

	    // Save new refresh token
	    refreshTokenService.createRefreshToken(
	            user,
	            refreshToken);

	    AuthResponse response =
	            new AuthResponse(
	                    accessToken,
	                    refreshToken);

	    return new ApiResponse<>(
	            true,
	            "Token refreshed successfully",
	            response);
	}
	
	@Override
	public ApiResponse<?> logout(LogoutRequest request) {

	    RefreshToken refreshToken =
	            refreshTokenService.verifyToken(request.getRefreshToken());

	    refreshTokenService.revokeToken(refreshToken);

	    return new ApiResponse<>(
	            true,
	            "Logout successful",
	            null
	    );
	}
	
}
