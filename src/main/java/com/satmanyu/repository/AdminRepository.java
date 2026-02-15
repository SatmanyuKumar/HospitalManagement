package com.satmanyu.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.satmanyu.entity.Admin;


public interface AdminRepository extends JpaRepository<Admin, Long> {
	Optional<Admin>findByEmail(String email);

}
