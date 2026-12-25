package com.productHub.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.productHub.dto.request.CreateSubMenuRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.dto.response.PageResponse;
import com.productHub.dto.response.SubMenuResponse;
import com.productHub.entity.Menu;
import com.productHub.entity.SubMenu;
import com.productHub.exception.ResourceAlreadyExistsException;
import com.productHub.exception.ResourceNotFoundException;
import com.productHub.repository.MenuRepository;
import com.productHub.repository.SubMenuRepository;
import com.productHub.service.FileStorageService;
import com.productHub.service.SubMenuService;

@Service
public class SubMenuServiceImpl implements SubMenuService {

    private final SubMenuRepository subMenuRepository;
    private final MenuRepository menuRepository;
    private final FileStorageService fileStorageService;

    @Value("${app.base-url}")
    private String baseUrl;

    public SubMenuServiceImpl(
            SubMenuRepository subMenuRepository,
            MenuRepository menuRepository,
            FileStorageService fileStorageService) {

        this.subMenuRepository = subMenuRepository;
        this.menuRepository = menuRepository;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public ApiResponse<?> createSubMenu(CreateSubMenuRequest request) {

        Menu menu = menuRepository.findById(request.getMenuId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu not found"));

        if (!Boolean.TRUE.equals(menu.getActive())) {
            throw new ResourceNotFoundException("Menu is inactive");
        }

        if (subMenuRepository.findByNameAndMenuId(
                request.getName(),
                request.getMenuId()).isPresent()) {

            throw new ResourceAlreadyExistsException(
                    "Sub menu already exists");
        }

        String fileName = fileStorageService.saveFile(
                request.getIcon(),
                "submenus");

        SubMenu subMenu = new SubMenu();

        subMenu.setName(request.getName());
        subMenu.setIcon(fileName);
        subMenu.setActive(true);
        subMenu.setMenu(menu);

        subMenuRepository.save(subMenu);

        return new ApiResponse<>(
                true,
                "Sub menu created successfully",
                null);
    }

    @Override
    public ApiResponse<?> getAllSubMenus(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword,
            Long menuId) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<SubMenu> subMenuPage;

        boolean hasKeyword = keyword != null && !keyword.isBlank();
        boolean hasMenu = menuId != null;

        if (hasMenu && hasKeyword) {

            subMenuPage = subMenuRepository
                    .findByMenuIdAndActiveTrueAndNameContainingIgnoreCase(
                            menuId,
                            keyword,
                            pageable);

        } else if (hasMenu) {

            subMenuPage = subMenuRepository
                    .findByMenuIdAndActiveTrue(
                            menuId,
                            pageable);

        } else if (hasKeyword) {

            subMenuPage = subMenuRepository
                    .findByActiveTrueAndNameContainingIgnoreCase(
                            keyword,
                            pageable);

        } else {

            subMenuPage = subMenuRepository
                    .findByActiveTrue(pageable);
        }

        List<SubMenuResponse> responses = subMenuPage
                .getContent()
                .stream()
                .map(this::mapToResponse)
                .toList();

        PageResponse<SubMenuResponse> pageResponse =
                new PageResponse<>();

        pageResponse.setContent(responses);
        pageResponse.setPage(subMenuPage.getNumber());
        pageResponse.setSize(subMenuPage.getSize());
        pageResponse.setTotalElements(subMenuPage.getTotalElements());
        pageResponse.setTotalPages(subMenuPage.getTotalPages());
        pageResponse.setFirst(subMenuPage.isFirst());
        pageResponse.setLast(subMenuPage.isLast());

        return new ApiResponse<>(
                true,
                "Sub menus fetched successfully",
                pageResponse);
    }
    
    @Override
    public ApiResponse<?> getSubMenuById(Long id) {

        SubMenu subMenu = subMenuRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sub menu not found"));

        if (!Boolean.TRUE.equals(subMenu.getActive())) {
            throw new ResourceNotFoundException(
                    "Sub menu not found");
        }

        SubMenuResponse response = mapToResponse(subMenu);

        return new ApiResponse<>(
                true,
                "Sub menu fetched successfully",
                response);
    }
    
    @Override
    public ApiResponse<?> updateSubMenu(
            Long id,
            CreateSubMenuRequest request) {

        SubMenu subMenu = subMenuRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sub menu not found"));

        Menu menu = menuRepository.findById(request.getMenuId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Menu not found"));

        Optional<SubMenu> existing =
                subMenuRepository.findByNameIgnoreCaseAndMenuId(
                        request.getName(),
                        request.getMenuId());

        if (existing.isPresent()
                && !existing.get().getId().equals(id)) {

            throw new ResourceAlreadyExistsException(
                    "Sub menu already exists");
        }

        subMenu.setName(request.getName());

        subMenu.setMenu(menu);

        if (request.getIcon() != null
                && !request.getIcon().isEmpty()) {

            fileStorageService.deleteFile(
                    subMenu.getIcon(),
                    "submenus");

            String fileName =
                    fileStorageService.saveFile(
                            request.getIcon(),
                            "submenus");

            subMenu.setIcon(fileName);
        }

        subMenuRepository.save(subMenu);

        return new ApiResponse<>(
                true,
                "Sub menu updated successfully",
                mapToResponse(subMenu));
    }
    
    @Override
    public ApiResponse<?> deleteSubMenu(Long id) {

        SubMenu subMenu = subMenuRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sub menu not found"));

        if (!Boolean.TRUE.equals(subMenu.getActive())) {
            throw new ResourceAlreadyExistsException(
                    "Sub menu is already deleted");
        }

        subMenu.setActive(false);

        subMenuRepository.save(subMenu);

        return new ApiResponse<>(
                true,
                "Sub menu deleted successfully",
                null);
    }
    
    private SubMenuResponse mapToResponse(SubMenu subMenu) {

        SubMenuResponse response = new SubMenuResponse();

        response.setId(subMenu.getId());
        response.setName(subMenu.getName());

        response.setIcon(
                baseUrl +
                "/uploads/submenus/" +
                subMenu.getIcon());

        response.setActive(subMenu.getActive());

        response.setMenuId(subMenu.getMenu().getId());
        response.setMenuName(subMenu.getMenu().getName());

        return response;
    }
    
    
    
    
}