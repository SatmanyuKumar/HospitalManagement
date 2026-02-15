package com.satmanyu.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.satmanyu.entity.DoctorProfile;


public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, Long> {
	Optional<DoctorProfile> findByDepartment(String department);
	Page<DoctorProfile> findByDepartmentAndCityAndFeesPerConsultLessThan(
            String department,
            String city,
            double feesPerConsult,
            Pageable pageable
    );

}
