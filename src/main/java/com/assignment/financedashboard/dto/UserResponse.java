package com.assignment.financedashboard.dto;

import java.time.LocalDateTime;

import com.assignment.financedashboard.enums.Role;
import com.assignment.financedashboard.enums.Status;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
	
	private Long id;
	
	private String email;

	private Role role;
	
	private Status status;
	
	private LocalDateTime createdAt;

}
