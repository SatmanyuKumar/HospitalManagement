package com.satmanyu.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.satmanyu.entity.Availability;

public interface AvailabilityRepository extends JpaRepository<Availability,Long > {
	List<Availability>findByDoctorIdAndDate(
			Long doctorId,
			LocalDate date
			);
	long countByDoctorId(Long doctorId);
	@Query("""
			SELECT a FROM Availability a 
			WHERE a.doctor.id = :doctorId 
			AND a.date = :date
			AND (a.startTime < :endTime AND a.endTime > :startTime)
			""")
	List<Availability> findOverlappingSlots(
	        Long doctorId,
	        LocalDate date,
	        LocalTime startTime,
	        LocalTime endTime
	);
	

}
