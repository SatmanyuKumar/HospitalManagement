package com.satmanyu.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.satmanyu.dto.DoctorDto;
import com.satmanyu.dto.SlotResponseDto;
import com.satmanyu.service.DoctorService;

@RestController
@RequestMapping("/api")
public class DoctorController {
	
	 @Autowired
	    private DoctorService doctorService;

	    @GetMapping("/doctors")
	    public Page<DoctorDto> listDoctors(
	            @RequestParam String department,
	            @RequestParam String city,
	            @RequestParam(name = "fees_lt") double feesPerConsult,
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "10") int size) {

	        return doctorService.listDoctors(department, city, feesPerConsult, page, size);
	    }
	    
	    
	    @GetMapping("/doctors/{id}")
	    public ResponseEntity<DoctorDto> getDoctor(@PathVariable Long id) {
	        return ResponseEntity.ok(doctorService.getDoctorProfile(id));
	    }
	    
	    
	   
	    @GetMapping("/doctors/{id}/availability")
	    public List<SlotResponseDto> getSlots(
	            @PathVariable Long id,
	            @RequestParam LocalDate date
	    ) {
	        return doctorService.getSlots(id, date);
	    }



}
