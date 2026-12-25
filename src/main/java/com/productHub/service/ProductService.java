package com.productHub.service;

import org.springframework.stereotype.Service;

import com.productHub.dto.request.CreateProductRequest;
import com.productHub.dto.response.ApiResponse;

public interface ProductService {
	ApiResponse<?> createProduct(CreateProductRequest request);
	
	ApiResponse<?> getAllProducts(

	        int page,

	        int size,

	        String sortBy,

	        String direction,

	        String keyword,

	        Long menuId,

	        Long subMenuId,

	        Boolean newLaunch,

	        Boolean bestSeller,

	        Boolean featured,

	        Boolean trending
	);
	
	
}
