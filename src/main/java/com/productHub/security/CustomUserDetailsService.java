package com.productHub.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.productHub.entity.User;
import com.productHub.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService  {

	private final UserRepository  repository;
	
	public CustomUserDetailsService (UserRepository repository) {
		this.repository = repository;
	}
	
	public UserDetails loadUserByUsername (String username ) 
	throws UsernameNotFoundException {
		User user = repository.findByEmail(username)
				.orElseThrow(()->
				new UsernameNotFoundException("User Not Found"));
		
		return new CustomUserDetails(user);
	}
	
}
