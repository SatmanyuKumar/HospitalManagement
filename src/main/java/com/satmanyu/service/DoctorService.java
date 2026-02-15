package com.satmanyu.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;

import com.satmanyu.dto.DoctorDto;
import com.satmanyu.dto.DoctorRegisterRequestDto;
import com.satmanyu.dto.DoctorResponseDto;
import com.satmanyu.dto.SlotResponseDto;

public interface DoctorService {
	
	DoctorResponseDto registerDoctor(DoctorRegisterRequestDto  doctorRegisterRequestDto);
	DoctorDto getDoctorProfile(Long doctorId);
	public List<SlotResponseDto> getSlots(Long doctorId, LocalDate date);
	Page<DoctorDto> listDoctors(String department, String city, double fees, int page, int size);

}
