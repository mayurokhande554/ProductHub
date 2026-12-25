package com.productHub.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.productHub.dto.request.CreateSubMenuRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.service.SubMenuService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/submenus")
@Validated
public class SubMenuAdminController {

    private final SubMenuService subMenuService;

    public SubMenuAdminController(SubMenuService subMenuService) {
        this.subMenuService = subMenuService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<?>> createSubMenu(
            @Valid @ModelAttribute CreateSubMenuRequest request) {

        return ResponseEntity.ok(
                subMenuService.createSubMenu(request));
    }
    
    @PutMapping(value="/{id}", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<?>> updateSubMenu(
            @PathVariable Long id,
            @ModelAttribute CreateSubMenuRequest request){

        return ResponseEntity.ok(
                subMenuService.updateSubMenu(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteSubMenu(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subMenuService.deleteSubMenu(id));
    }
}