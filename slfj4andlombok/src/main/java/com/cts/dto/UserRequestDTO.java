package com.cts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDTO {
	@NotBlank(message = "User Name is required")
	@Size(min = 3,max=30,message = "User name must contain 3 to 30 characters")
	private String userName;
	@NotBlank(message = "Email is required")
	@Email(message = "Enter valid email")
	private String email;
	@NotBlank(message = "password is required")
	private String password;
}
