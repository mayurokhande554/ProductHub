package com.productHub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productHub.entity.RefreshToken;
import com.productHub.entity.User;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {

	Optional<RefreshToken> findByToken(String token);
	Optional<RefreshToken> findByUser(User user);
	void deleteByUser(User user);
	List<RefreshToken> findByUserAndRevokedFalse(User user);
}
