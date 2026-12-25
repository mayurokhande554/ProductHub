package com.productHub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productHub.entity.ProductImage;

public interface ProductImageRepository
        extends JpaRepository<ProductImage, Long> {

}