package com.productHub.service;

import java.util.List;

import com.productHub.dto.request.CreateMenuRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.dto.response.MenuResponse;

public interface MenuService {

	ApiResponse<?> createMenu(CreateMenuRequest request);
	ApiResponse<MenuResponse> getMenuById(Long id);
	ApiResponse<?> getAllMenus(
	        int page,
	        int size,
	        String sortBy,
	        String direction,
	        String keyword);
	ApiResponse<?> updateMenu(Long id, CreateMenuRequest request);
	void deleteFile(String fileName,String folderName);
	ApiResponse<?> deleteMenu(Long id);
}
