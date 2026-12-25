package com.productHub.service;

import java.util.Optional;

import com.productHub.entity.User;

public interface UserService {

	User save(User user);
	
	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);
}
