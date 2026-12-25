package com.productHub.dto.request;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateSubMenuRequest {

    @NotBlank(message = "Sub menu name is required")
    private String name;

    @NotNull(message = "Menu is required")
    private Long menuId;

    @NotNull(message = "Icon is required")
    private MultipartFile icon;

    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

	public Long getMenuId() {
		return menuId;
	}

	public void setMenuId(Long menuId) {
		this.menuId = menuId;
	}

    public MultipartFile getIcon() {
        return icon;
    }

    public void setIcon(MultipartFile icon) {
        this.icon = icon;
    }
}