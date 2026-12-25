package com.productHub.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.productHub.dto.response.ApiResponse;
import com.productHub.service.SubMenuService;

@RestController
@RequestMapping("/api/submenus")			
public class SubMenuController {

    private final SubMenuService subMenuService;

    public SubMenuController(SubMenuService subMenuService) {
        this.subMenuService = subMenuService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllSubMenus(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction,

            @RequestParam(defaultValue = "")
            String keyword,

            @RequestParam(required = false)
            Long menuId) {

        return ResponseEntity.ok(
                subMenuService.getAllSubMenus(
                        page,
                        size,
                        sortBy,
                        direction,
                        keyword,
                        menuId));
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getSubMenuById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subMenuService.getSubMenuById(id));
    }	
}