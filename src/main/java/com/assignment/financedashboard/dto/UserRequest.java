package com.assignment.financedashboard.dto;

import com.assignment.financedashboard.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {	
	
	@Email(message="Invalid email format")
	@NotBlank(message= "Email is needed.")
	private String email;
	
	@NotBlank(message= "Password is needed.")
	private String password;
	
	@NotNull(message="Role of user is needed.")
	private Role role;

}
