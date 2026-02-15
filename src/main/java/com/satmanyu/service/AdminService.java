package com.satmanyu.service;

import java.util.List;

import com.satmanyu.dto.AvailabilityRequestDto;



public interface AdminService {
	
	
	void addAvailability(Long doctorId ,List<AvailabilityRequestDto> slots);



	
}
