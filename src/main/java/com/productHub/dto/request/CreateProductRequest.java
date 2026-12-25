package com.productHub.dto.request;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequest {

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal price;

    private BigDecimal discountPrice;

    @NotNull
    @Positive
    private Integer stock;

    @NotNull
    private Long subMenuId;

    @NotNull
    private MultipartFile thumbnail;

    private List<MultipartFile> images;

    private Boolean newLaunch = false;

    private Boolean bestSeller = false;

    private Boolean featured = false;

    private Boolean trending = false;

    // getters setters
}