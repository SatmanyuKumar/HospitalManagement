package com.satmanyu.service.implimentation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.satmanyu.dto.AvailabilityRequestDto;
import com.satmanyu.entity.Availability;
import com.satmanyu.entity.Doctor;
import com.satmanyu.exception.DoctorNotFoundException;
import com.satmanyu.exception.SlotOverlapException;
import com.satmanyu.exception.WrongSlotDurationException;
import com.satmanyu.repository.AvailabilityRepository;
import com.satmanyu.repository.DoctorRepository;
import com.satmanyu.service.AdminService;

@Transactional
@Service
public class AdminServiceImpl implements AdminService {
	

    private final DoctorRepository doctorRepository;
    private final AvailabilityRepository availabilityRepository;
    
    public AdminServiceImpl(
            DoctorRepository doctorRepository,
            AvailabilityRepository availabilityRepository) {

this.doctorRepository = doctorRepository;
this.availabilityRepository=availabilityRepository;
}
   
    

	
	@Override
	public void addAvailability(Long doctorId,  List<AvailabilityRequestDto> slots) {
		// TODO Auto-generated method stub
		
		Doctor doctor = doctorRepository.findById(doctorId)
	            .orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));
		
		for(AvailabilityRequestDto slot : slots) {
		
		
		List<Availability> existing = availabilityRepository.findOverlappingSlots(
                doctorId,
                slot.getDate(),
                slot.getStartTime(),
                slot.getEndTime()
        );
		long minutes = java.time.Duration
		        .between(slot.getStartTime(), slot.getEndTime())
		        .toMinutes();
		 if (!existing.isEmpty()) {
	            throw new SlotOverlapException("Time slot overlaps with existing slot");
	        }
		 if(minutes!=Availability.getDurationMinutes()) {
			 throw new WrongSlotDurationException("Invalid Slot duration time , it cannot be more and less than 30 choose coorectly");
		 }
		   Availability availability=new Availability();
	        availability.setDoctor(doctor);
	        availability.setDate(slot.getDate());
	        availability.setStartTime(slot.getStartTime());
	        availability.setEndTime(slot.getEndTime());

	        availabilityRepository.save(availability);
		
	}
		
	}
	

	




}
