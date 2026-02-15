package com.satmanyu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satmanyu.dto.DoctorRegisterRequestDto;
import com.satmanyu.dto.DoctorResponseDto;
import com.satmanyu.service.DoctorService;

@RequestMapping("/auth")
@RestController
public class DoctorRegisterController {
	
	private final DoctorService docService;
	
	 // Constructor injection
	 public DoctorRegisterController( DoctorService docService) {
	        this.docService = docService;
	    }

	
	 @PostMapping("/register/doctor")
	 @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<DoctorResponseDto> registerDoctor(
	            @RequestBody DoctorRegisterRequestDto doctorLoginRequestDto) {

	        DoctorResponseDto savedDoctor = docService.registerDoctor(doctorLoginRequestDto);
	        return ResponseEntity.ok(savedDoctor);
	    }

}
