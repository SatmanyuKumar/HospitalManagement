package com.satmanyu.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class AdminLoginResponseDto {
	
	
	@Email
	private String email;
	
	private String password;

}
