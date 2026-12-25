package com.productHub.service;

import com.productHub.dto.request.CreateSubMenuRequest;
import com.productHub.dto.response.ApiResponse;

public interface SubMenuService {

    ApiResponse<?> createSubMenu(CreateSubMenuRequest request);
    
    ApiResponse<?> getAllSubMenus(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword,
            Long menuId);

    ApiResponse<?> getSubMenuById(Long id);
    
    ApiResponse<?> updateSubMenu(
            Long id,
            CreateSubMenuRequest request);
    
    ApiResponse<?> deleteSubMenu(Long id);
}