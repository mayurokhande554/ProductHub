package com.productHub.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productHub.dto.request.CreateProductRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/products")
public class ProductAdminController {

    private final ProductService productService;

    public ProductAdminController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<?>> createProduct(
            @Valid
            @ModelAttribute
            CreateProductRequest request) {

        return ResponseEntity.ok(
                productService.createProduct(request));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllProducts(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String direction,

            @RequestParam(defaultValue = "") String keyword,

            @RequestParam(required = false) Long menuId,

            @RequestParam(required = false) Long subMenuId,

            @RequestParam(required = false) Boolean newLaunch,

            @RequestParam(required = false) Boolean bestSeller,

            @RequestParam(required = false) Boolean featured,

            @RequestParam(required = false) Boolean trending) {

        return ResponseEntity.ok(

                productService.getAllProducts(

                        page,

                        size,

                        sortBy,

                        direction,

                        keyword,

                        menuId,

                        subMenuId,

                        newLaunch,

                        bestSeller,

                        featured,

                        trending));
    }
}
