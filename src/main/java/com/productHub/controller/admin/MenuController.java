package com.productHub.controller.admin;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productHub.dto.request.CreateMenuRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.service.MenuService;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

	private final MenuService menuService;
	
	public MenuController(MenuService menuService) {
		this.menuService = menuService;
	}
	
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@PreAuthorize("hasRole('ADMIN')")
	public ApiResponse<?> createMenu(@Validated @RequestBody @ModelAttribute CreateMenuRequest request){
		return menuService.createMenu(request);
	}
	
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<?>> getMenus(
			 @RequestParam(defaultValue = "0")
		        int page,

		        @RequestParam(defaultValue = "10")
		        int size,

		        @RequestParam(defaultValue = "id")
		        String sortBy,

		        @RequestParam(defaultValue = "asc")
		        String direction,

		        @RequestParam(defaultValue = "")
		        String keyword){
		
		return ResponseEntity.ok(

	            menuService.getAllMenus(
	                    page,
	                    size,
	                    sortBy,
	                    direction,
	                    keyword));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> getMenuById(@PathVariable Long id)
	{
		return ResponseEntity.ok(menuService.getMenuById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> updateMenu(@PathVariable Long id, @ModelAttribute CreateMenuRequest request){
		return ResponseEntity.ok(menuService.updateMenu(id, request));
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> deleteMenu(@PathVariable Long id)
	{
		return ResponseEntity.ok(menuService.deleteMenu(id));
	}
	
}
