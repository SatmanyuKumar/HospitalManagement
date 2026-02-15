package com.satmanyu.service.implimentation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.satmanyu.dto.DoctorDto;
import com.satmanyu.dto.DoctorRegisterRequestDto;
import com.satmanyu.dto.DoctorResponseDto;
import com.satmanyu.dto.SlotResponseDto;
import com.satmanyu.entity.Availability;
import com.satmanyu.entity.Doctor;
import com.satmanyu.entity.DoctorProfile;
import com.satmanyu.entity.Role;
import com.satmanyu.exception.DoctorNotFoundException;
import com.satmanyu.exception.UserAlreadyExistsException;
import com.satmanyu.repository.AvailabilityRepository;
import com.satmanyu.repository.DoctorProfileRepository;
import com.satmanyu.repository.DoctorRepository;
import com.satmanyu.security.JwtUtil;
import com.satmanyu.service.DoctorService;

@Transactional
@Service
public class DoctorServiceImpl implements DoctorService {
	
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;
    private final DoctorProfileRepository doctorProfileRepository;
    private final AvailabilityRepository availabilityRepository;
    
    public DoctorServiceImpl(
            DoctorRepository doctorRepository,
            PasswordEncoder passwordEncoder,
            DoctorProfileRepository doctorProfileRepository,
            AvailabilityRepository availabilityRepository) {


this.doctorRepository = doctorRepository;
this.passwordEncoder = passwordEncoder;
this.doctorProfileRepository=doctorProfileRepository;
this.availabilityRepository=availabilityRepository;
}
    
    @Autowired
    private JwtUtil jwtUtil;




	@Override
	public DoctorResponseDto registerDoctor(DoctorRegisterRequestDto request) {
		// TODO Auto-generated method stub
		
//		Doctor d=doctorRepository.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("Invalid email or password"));
		if(doctorRepository.findByEmail(request.getEmail()).isPresent())
			throw new UserAlreadyExistsException(request.getEmail()+" this is already Exists");
		
		else {
			Doctor d=new Doctor();
			d.setEmail(request.getEmail());
			d.setName(request.getName());
			d.setPhone(request.getPhone());
			d.setRole(Role.DOCTOR);
			d.setPassword(passwordEncoder.encode(request.getPassword()));
	
		Doctor doctor=doctorRepository.save(d);
		
		DoctorProfile doctorProfile=new DoctorProfile();
		doctorProfile.setClinicAddress(request.getClinicAddress());
		doctorProfile.setDepartment(request.getDepartment());
		doctorProfile.setExperienceYears(request.getExperienceYears());
		doctorProfile.setClinicAddress(request.getClinicAddress());
		doctorProfile.setDepartment(request.getDepartment());
		doctorProfile.setFeesPerConsult(request.getFeesPerConsult());
		doctorProfile.setSpecialization(request.getSpecialization());
		doctorProfile.setDoctor(doctor);
		doctorProfileRepository.save(doctorProfile);
		
		String token = jwtUtil.generateToken(
		        request.getEmail(),"DOCTOR"			        
		);
		return new  DoctorResponseDto(token,d.getId()  );
		}
		
	}



	@Override
	public Page<DoctorDto> listDoctors(String department, String city, double fees, int page, int size) {
	    Pageable pageable = PageRequest.of(page, size);

	    

	    

	    Page<DoctorProfile> profiles =
	            doctorProfileRepository.findByDepartmentAndCityAndFeesPerConsultLessThan(
	                    department, city, fees, pageable);
	    return profiles.map(profile -> {
	        DoctorDto dto = new DoctorDto();
	        Doctor doctor = profile.getDoctor();

	        dto.setId(doctor.getId());
	        dto.setName(doctor.getName());
	        dto.setDepartment(profile.getDepartment());
	        dto.setCity(profile.getCity());
	        dto.setFeesPerConsult(profile.getFeesPerConsult());
	        dto.setSpecialization(profile.getSpecialization());
	        dto.setExperienceYears(profile.getExperienceYears());

	        return dto;
	    });
	}

	@Override
	public DoctorDto getDoctorProfile(Long doctorId) {
		// TODO Auto-generated method stub
		
		DoctorProfile profile= doctorProfileRepository.findById(doctorId).
				orElseThrow(()  -> new DoctorNotFoundException("Doctor not found with id: " + doctorId));

		
		Doctor doctor= profile.getDoctor();
		
//		long count = availabilityRepository.countByDoctorId(doctorId);
		
		 DoctorDto dto = new DoctorDto();
		    dto.setId(doctor.getId());
		    dto.setName(doctor.getName());
		    dto.setDepartment(profile.getDepartment());
		    dto.setCity(profile.getCity());
		    dto.setFeesPerConsult(profile.getFeesPerConsult());
		    dto.setExperienceYears(profile.getExperienceYears());
		    dto.setSpecialization(profile.getSpecialization());
//		    dto.setAvailabilityCount(count);

		    return dto;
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
	            
	            time = time.plusMinutes(Availability.getDurationMinutes());
	           
	        }
	    }

	    return slots;
	}




}
