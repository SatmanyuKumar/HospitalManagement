package com.satmanyu.service;

import java.time.LocalDate;
import java.util.List;

import com.satmanyu.dto.PatientRegisterRequestdto;
import com.satmanyu.dto.PatientResponseDto;
import com.satmanyu.dto.SlotResponseDto;

public interface PatientService {
	PatientResponseDto registerPatient(PatientRegisterRequestdto patientRegisterRequestdto);
	public List<SlotResponseDto> getSlots(Long doctorId, LocalDate date);
}
