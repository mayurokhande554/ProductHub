package com.productHub.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.productHub.entity.User;
import com.productHub.repository.UserRepository;
import com.productHub.service.UserService;

@Service
public class UserServiceImpl implements UserService {
  private final UserRepository userRepository;
  
  public UserServiceImpl(UserRepository userRepository) {
	  this.userRepository = userRepository;
  }
  	
  @Override
  public User save(User user) {
	 return userRepository.save(user); 	
  }
  
  @Override
  public Optional<User> findByEmail(String email){
	  return userRepository.findByEmail(email);
  }
  
  @Override
  public boolean existsByEmail(String email) {
	  return userRepository.existsByEmail(email);
  }
}
