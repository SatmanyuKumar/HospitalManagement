package com.satmanyu.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.satmanyu.dto.LoginRequestDto;
import com.satmanyu.dto.LoginResponseDto;
import com.satmanyu.service.AuthService;

@RestController
public class AuthController {

    private final AuthService authService;

    // Constructor injection
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

  

    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
    	
    	LoginResponseDto l=authService.login(loginRequestDto);
    	
    	return ResponseEntity.ok(l);
    }

    

   
}
