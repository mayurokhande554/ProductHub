package com.productHub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {

	@NotBlank(message = "Name is requred")
	@Size(min=3,max=100,message ="name must be betn 3 and 100 character")
	private String name;
	
	@NotBlank(message= "Email is required")
	@Email(message="Enter a valid mail")
	private String email;
	
	@NotBlank(message ="password is required")
	@Size(min = 6, max = 20,message= "Password must be betn 6 and 20 characters")
	private String password;
	
	public SignupRequest() {
		
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;	
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
