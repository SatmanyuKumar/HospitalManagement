package com.satmanyu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satmanyu.dto.AvailabilityRequestDto;
import com.satmanyu.service.AdminService;

@RestController
@RequestMapping("/api")
public class AdminController {
	
	
	@Autowired
	private AdminService adminService;
	
	 @PostMapping("/doctors/{id}/availability")
	 @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<String>addAvailability( @PathVariable Long id,
	            @RequestBody List<AvailabilityRequestDto> slots) {
	        
		 adminService.addAvailability(id, slots);
	        return ResponseEntity.ok("Availability added");
	    	
	    }
	 
	 

}
