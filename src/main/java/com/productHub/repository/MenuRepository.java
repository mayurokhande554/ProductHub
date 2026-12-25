package com.productHub.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.productHub.entity.Menu;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {

	Optional<Menu> findByName(String name);
	
	Page<Menu> findByActiveTrue(Pageable pageable);
	
	Page<Menu> findByActiveTrueAndNameContainingIgnoreCase(
	String keyword,
	Pageable pageable);	
}
