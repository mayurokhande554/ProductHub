package com.productHub.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.productHub.dto.request.CreateMenuRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.dto.response.MenuResponse;
import com.productHub.dto.response.PageResponse;
import com.productHub.entity.Menu;
import com.productHub.exception.ResourceAlreadyExistsException;
import com.productHub.exception.ResourceNotFoundException;
import com.productHub.repository.MenuRepository;
import com.productHub.service.FileStorageService;
import com.productHub.service.MenuService;

@Service
public class MenuServiceImpl implements MenuService {

	private final MenuRepository menuRepository;
	private final FileStorageService fileStorageService;
	
	@Value("${app.base-url}")
	private String baseUrl;
	
	@Value("${file.upload-dir}")
	private String uploadDir;

	public MenuServiceImpl(MenuRepository menuRepository,FileStorageService fileStorageService) {
		this.menuRepository = menuRepository;
		this.fileStorageService = fileStorageService;
	}

	@Override
	public ApiResponse<?> createMenu(CreateMenuRequest request) {

		if (menuRepository.findByName(request.getName()).isPresent()) {
			throw new ResourceAlreadyExistsException("Menu already exists");
		}

		Menu menu = new Menu();

		menu.setName(request.getName());
		String fileName = fileStorageService.saveFile(request.getIcon(),"menus");
		menu.setIcon(fileName);
		menu.setActive(true);

		menuRepository.save(menu);

		return new ApiResponse<>(true, "Menu created successfully", null);
	}

	@Override
	public ApiResponse<?> getAllMenus(
			int page,
	        int size,
	        String sortBy,
	        String direction,
	        String keyword) {
		
			Sort sort = direction.equalsIgnoreCase("desc")

		            ? Sort.by(sortBy).descending()

		            : Sort.by(sortBy).ascending();
			
			 Pageable pageable = PageRequest.of(
			            page,
			            size,
			            sort);

			    Page<Menu> menuPage;
			    
			    if (keyword == null || keyword.isBlank()) {

			        menuPage = menuRepository.findByActiveTrue(pageable);

			    } else {

			        menuPage = menuRepository
			                .findByActiveTrueAndNameContainingIgnoreCase(
			                        keyword,
			                        pageable);
			    }
			    
			    
			    List<MenuResponse> response =

			            menuPage.getContent()

			                    .stream()

			                    .map(menu -> {

			                        MenuResponse dto =
			                                new MenuResponse();

			                        dto.setId(menu.getId());

			                        dto.setName(menu.getName());

			                        dto.setIcon(
			                                baseUrl +
			                                "/uploads/menus/" +
			                                menu.getIcon());

			                        dto.setActive(
			                                menu.getActive());

			                        return dto;

			                    })

			                    .toList();
			    
			    PageResponse<MenuResponse> pageResponse =
			            new PageResponse<>();

			    pageResponse.setContent(response);
			    pageResponse.setPage(menuPage.getNumber());
			    pageResponse.setSize(menuPage.getSize());
			    pageResponse.setTotalElements(menuPage.getTotalElements());
			    pageResponse.setTotalPages(menuPage.getTotalPages());
			    pageResponse.setFirst(menuPage.isFirst());
			    pageResponse.setLast(menuPage.isLast());

			    
		return new ApiResponse<>(true, "Menus fetched Successfully", pageResponse);
	}
	
	
	public ApiResponse<MenuResponse> getMenuById(Long id){
		Menu menu = menuRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Menu not found"));
		
		MenuResponse response = new MenuResponse();
		
		response.setId(menu.getId());
		response.setName(menu.getName());
		response.setIcon(baseUrl + "/upoad/menus/"+menu.getIcon());
		response.setActive(menu.getActive());
		
		return new ApiResponse<>(
				true,
				"Menu fetched Successfully",
				response);
	}
	
	@Override
	public ApiResponse<?> updateMenu(Long id, CreateMenuRequest request) {

	    Menu menu = menuRepository.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Menu not found"));

	    // Update name only if provided
	    if (request.getName() != null && !request.getName().trim().isEmpty()) {

	        if (!menu.getName().equalsIgnoreCase(request.getName().trim())) {

	            if (menuRepository.findByName(request.getName().trim()).isPresent()) {
	                throw new ResourceAlreadyExistsException("Menu already exists");
	            }
	        }

	        menu.setName(request.getName().trim());
	    }

	    // Update icon only if provided
	    if (request.getIcon() != null && !request.getIcon().isEmpty()) {

	        if (menu.getIcon() != null) {
	            fileStorageService.deleteFile(menu.getIcon(), "menus");
	        }

	        String fileName = fileStorageService.saveFile(request.getIcon(), "menus");
	        menu.setIcon(fileName);
	    }

	    menuRepository.save(menu);

	    return new ApiResponse<>(
	            true,
	            "Menu updated successfully",
	            null);
	}
	
	
	@Override
	public void deleteFile(String fileName,
	                       String folderName) {

	    try {

	        Path path = Paths.get(uploadDir,
	                              folderName,
	                              fileName);

	        Files.deleteIfExists(path);

	    } catch (IOException e) {

	        throw new RuntimeException(
	                "Unable to delete file", e);
	    }
	}
	
	
public  ApiResponse<?> deleteMenu(Long id){
		
	Menu menu = menuRepository.findById(id).orElseThrow(
		()->	new ResourceNotFoundException("Menu not found"));
	
	
	
	if(!menu.getActive()) {
		throw new ResourceAlreadyExistsException("Menu Already Exists");
		
	}
	
	 menu.setActive(false);
	
	 menuRepository.save(menu);
	 
	return new ApiResponse<>(
		true,
		"Menu deleted successfully",
		null);
	
	}
}
