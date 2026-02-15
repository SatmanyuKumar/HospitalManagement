package com.satmanyu.service;

import com.satmanyu.dto.LoginRequestDto;
import com.satmanyu.dto.LoginResponseDto;



public interface AuthService {
	LoginResponseDto login(LoginRequestDto login);
	


	
}
