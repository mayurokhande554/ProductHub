package com.productHub.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.productHub.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product>{

    Optional<Product> findByNameIgnoreCaseAndSubMenuId(
            String name,
            Long subMenuId);

}