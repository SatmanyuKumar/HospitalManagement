package com.satmanyu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.satmanyu.dto.PatientRegisterRequestdto;
import com.satmanyu.dto.PatientResponseDto;
import com.satmanyu.service.PatientService;

@RestController
public class PatientRejisterController {
	
	private final PatientService service;
	
	// Constructor injection
	public PatientRejisterController(PatientService service) {
		// TODO Auto-generated constructor stub
		this.service=service;
	}
	
	 @PostMapping("/auth/register/patient")
	    public ResponseEntity<PatientResponseDto> registerPatient(
	            @RequestBody PatientRegisterRequestdto patientRegisterRequestdto) {
	        PatientResponseDto savedPatient = service.registerPatient(patientRegisterRequestdto);
	        return ResponseEntity.ok(savedPatient);
	    }

}
