package com.productHub.dto.response;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private BigDecimal discountPrice;

    private Integer stock;

    private String thumbnail;

    // Gallery Images
    private List<String> images;

    private Boolean active;

    private Boolean newLaunch;

    private Boolean bestSeller;

    private Boolean featured;

    private Boolean trending;

    private Long subMenuId;

    private String subMenuName;

    private Long menuId;

    private String menuName;

    public ProductResponse() {
    }
}