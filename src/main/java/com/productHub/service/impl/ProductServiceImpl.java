package com.productHub.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.productHub.dto.request.CreateProductRequest;
import com.productHub.dto.response.ApiResponse;
import com.productHub.dto.response.PageResponse;
import com.productHub.dto.response.ProductResponse;
import com.productHub.entity.Product;
import com.productHub.entity.ProductImage;
import com.productHub.entity.SubMenu;
import com.productHub.exception.ResourceAlreadyExistsException;
import com.productHub.exception.ResourceNotFoundException;
import com.productHub.repository.ProductImageRepository;
import com.productHub.repository.ProductRepository;
import com.productHub.repository.SubMenuRepository;
import com.productHub.service.FileStorageService;
import com.productHub.service.ProductService;
import com.productHub.specification.ProductSpecification;

import jakarta.transaction.Transactional;


@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;
	private final ProductImageRepository productImageRepository;
	private final SubMenuRepository subMenuRepository;
	private final FileStorageService fileStorageService;

	@Value("${app.base-url}")
	private String baseUrl;

	public ProductServiceImpl(
	        ProductRepository productRepository,
	        ProductImageRepository productImageRepository,
	        SubMenuRepository subMenuRepository,
	        FileStorageService fileStorageService) {

	    this.productRepository = productRepository;
	    this.productImageRepository = productImageRepository;
	    this.subMenuRepository = subMenuRepository;
	    this.fileStorageService = fileStorageService;
	}
	
	@Transactional
	@Override
	public ApiResponse<?> createProduct(CreateProductRequest request) {

	    // Duplicate validation

	    if (productRepository
	            .findByNameIgnoreCaseAndSubMenuId(
	                    request.getName(),
	                    request.getSubMenuId())
	            .isPresent()) {

	        throw new ResourceAlreadyExistsException(
	                "Product already exists");
	    }

	    // Find submenu

	    SubMenu subMenu = subMenuRepository.findById(
	            request.getSubMenuId())
	            .orElseThrow(() ->
	                    new ResourceNotFoundException(
	                            "Sub menu not found"));

	    // Upload thumbnail

	    String thumbnail = fileStorageService.saveFile(
	            request.getThumbnail(),
	            "products/thumbnails");

	    // Create Product

	    Product product = new Product();

	    product.setName(request.getName());
	    product.setDescription(request.getDescription());

	    product.setPrice(request.getPrice());
	    product.setDiscountPrice(request.getDiscountPrice());

	    product.setStock(request.getStock());

	    product.setThumbnail(thumbnail);

	    product.setSubMenu(subMenu);

	    product.setActive(true);

	    product.setNewLaunch(
	            Boolean.TRUE.equals(request.getNewLaunch()));

	    product.setBestSeller(
	            Boolean.TRUE.equals(request.getBestSeller()));

	    product.setFeatured(
	            Boolean.TRUE.equals(request.getFeatured()));

	    product.setTrending(
	            Boolean.TRUE.equals(request.getTrending()));

	    productRepository.save(product);

	    // Save Gallery Images

	    if (request.getImages() != null) {

	        for (MultipartFile image : request.getImages()) {

	            if (image.isEmpty()) {
	                continue;
	            }

	            String imageName =
	                    fileStorageService.saveFile(
	                            image,
	                            "products/gallery");

	            ProductImage productImage =
	                    new ProductImage();

	            productImage.setImage(imageName);

	            productImage.setProduct(product);

	            productImageRepository.save(productImage);
	        }
	    }
	    
	    product = productRepository.findById(product.getId())
	            .orElseThrow();


	    return new ApiResponse<>(
	            true,
	            "Product created successfully",
	            mapToResponse(product));
	}
	
	
	@Override
	public ApiResponse<?> getAllProducts(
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
	        Boolean trending) {

	    // HERE


	    Sort sort = direction.equalsIgnoreCase("desc")
	            ? Sort.by(sortBy).descending()
	            : Sort.by(sortBy).ascending();
	    
	    Pageable pageable = PageRequest.of(
	            page,
	            size,
	            sort);
	    
	    Specification<Product> specification =
	            Specification.where(ProductSpecification.isActive())
	                    .and(ProductSpecification.hasKeyword(keyword))
	                    .and(ProductSpecification.hasMenu(menuId))
	                    .and(ProductSpecification.hasSubMenu(subMenuId))
	                    .and(ProductSpecification.isNewLaunch(newLaunch))
	                    .and(ProductSpecification.isBestSeller(bestSeller))
	                    .and(ProductSpecification.isFeatured(featured))
	                    .and(ProductSpecification.isTrending(trending));
	    
	    Page<Product> productPage =
	            productRepository.findAll(
	                    specification,
	                    pageable);
	    
	    List<ProductResponse> products =
	            productPage.getContent()
	                    .stream()
	                    .map(this::mapToResponse)
	                    .toList();
	    
	    PageResponse<ProductResponse> response =
	            new PageResponse<>();

	    response.setContent(products);

	    response.setPage(productPage.getNumber());

	    response.setSize(productPage.getSize());

	    response.setTotalElements(productPage.getTotalElements());

	    response.setTotalPages(productPage.getTotalPages());
	    
	    
	    
	    return new ApiResponse<>(
	            true,
	            "Products fetched successfully",
	            response
	    );

	    
	    
	}
	
	
	private ProductResponse mapToResponse(Product product) {

	    ProductResponse dto = new ProductResponse();

	    dto.setId(product.getId());
	    dto.setName(product.getName());
	    dto.setDescription(product.getDescription());
	    dto.setPrice(product.getPrice());
	    dto.setDiscountPrice(product.getDiscountPrice());
	    dto.setStock(product.getStock());

	    dto.setThumbnail(
	            baseUrl +
	            "/uploads/products/thumbnails/" +
	            product.getThumbnail());

	    dto.setActive(product.getActive());
	    dto.setNewLaunch(product.getNewLaunch());
	    dto.setBestSeller(product.getBestSeller());
	    dto.setFeatured(product.getFeatured());
	    dto.setTrending(product.getTrending());

	    dto.setSubMenuId(product.getSubMenu().getId());
	    dto.setSubMenuName(product.getSubMenu().getName());

	    dto.setMenuId(product.getSubMenu().getMenu().getId());
	    dto.setMenuName(product.getSubMenu().getMenu().getName());

	    dto.setImages(
	            product.getImages()
	                   .stream()
	                   .map(image -> baseUrl +
	                           "/uploads/products/gallery/" +
	                           image.getImage())
	                   .toList());

	    return dto;
	}
}
