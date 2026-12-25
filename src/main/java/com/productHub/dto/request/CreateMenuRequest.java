package com.productHub.dto.request;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;

public class CreateMenuRequest {

	@NotBlank(message="Menu name is required")
	private String name;
	
	private MultipartFile icon;
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public MultipartFile  getIcon() {
		return icon;
	}
	
	public void setIcon(MultipartFile icon) {
		this.icon = icon;
	}
}
