package com.satmanyu.service.implimentation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.satmanyu.dto.PatientRegisterRequestdto;
import com.satmanyu.dto.PatientResponseDto;
import com.satmanyu.dto.SlotResponseDto;
import com.satmanyu.entity.Availability;
import com.satmanyu.entity.Patient;
import com.satmanyu.entity.Role;
import com.satmanyu.exception.UserAlreadyExistsException;
import com.satmanyu.repository.AvailabilityRepository;
import com.satmanyu.repository.PatientRepository;
import com.satmanyu.security.JwtUtil;
import com.satmanyu.service.PatientService;

@Transactional
@Service
public class PatientServiceImpl implements PatientService{
	
	private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final AvailabilityRepository availabilityRepository;
    public PatientServiceImpl(PatientRepository patientRepository,
            PasswordEncoder passwordEncoder, AvailabilityRepository availabilityRepository) {

this.patientRepository = patientRepository;
this.passwordEncoder = passwordEncoder;
this.availabilityRepository=availabilityRepository;
}
    
    @Autowired
    private JwtUtil jwtUtil;

	@Override
	public PatientResponseDto registerPatient(PatientRegisterRequestdto patientRequest) {
		// TODO Auto-generated method stub
		
		 if (patientRepository.findByEmail(patientRequest.getEmail()).isPresent()) {
		        throw new UserAlreadyExistsException("Patient email already exists");
		    }
		
			 patientRequest.setPassword(
		                passwordEncoder.encode(patientRequest.getPassword())
		        );
			 Patient patient = new Patient();
			    patient.setName(patientRequest.getName());
			    patient.setAge(patientRequest.getAge());
			    patient.setPhone(patientRequest.getPhone());
			    patient.setEmail(patientRequest.getEmail());
			    patient.setPassword(patientRequest.getPassword());
			    patient.setAddress(patientRequest.getAddress());
			    patient.setGender(patientRequest.getGender());
			    patient.setBloodGroup(patientRequest.getBloodGroup());
			    patient.setEmergencyContact(patientRequest.getEmergencyContact());
			    patient.setRole(Role.PATIENT);
		
		
			    patientRepository.save(patient);
			    
			    String token=jwtUtil.generateToken(patient.getEmail(),"PATIENT");
			   return new PatientResponseDto(patient.getId(),token);
	}
	
	@Override
	public List<SlotResponseDto> getSlots(Long doctorId, LocalDate date) {

	    List<Availability> availabilities =
	            availabilityRepository.findByDoctorIdAndDate(doctorId, date);

	    List<SlotResponseDto> slots = new ArrayList<>();

	    for (Availability a : availabilities) {

	        LocalTime time = a.getStartTime();

	        while (time.isBefore(a.getEndTime())) {

	            SlotResponseDto dto = new SlotResponseDto();
	            dto.setTimeSlot(time.toString());
	            dto.setIsBooked(a.getIsBooked());

	            slots.add(dto);
	            return slots;
	           
	        }
	    }

	    return slots;
	}


	




}
