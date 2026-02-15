package com.satmanyu.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.satmanyu.entity.Patient;


public interface PatientRepository  extends JpaRepository<Patient, Long> {
	
	  boolean existsByEmail(String email);
	  Optional<Patient> findByEmail(String email);

}
