package com.satmanyu.dto;

import com.satmanyu.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {
	
	
    private String jwtToken;
    private Role role;

}
