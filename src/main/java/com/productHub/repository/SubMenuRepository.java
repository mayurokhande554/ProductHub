package com.productHub.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.productHub.entity.SubMenu;

public interface SubMenuRepository extends JpaRepository<SubMenu, Long> {
	
	 Optional<SubMenu> findByNameIgnoreCaseAndMenuId(
	            String name,
	            Long menuId);

    Optional<SubMenu> findByNameAndMenuId(String name, Long menuId);

    Page<SubMenu> findByActiveTrue(Pageable pageable);

    Page<SubMenu> findByMenuIdAndActiveTrue(Long menuId, Pageable pageable);

    Page<SubMenu> findByActiveTrueAndNameContainingIgnoreCase(
            String keyword,
            Pageable pageable);
    
    Page<SubMenu> findByMenuIdAndActiveTrueAndNameContainingIgnoreCase(
            Long menuId,
            String keyword,
            Pageable pageable);

}