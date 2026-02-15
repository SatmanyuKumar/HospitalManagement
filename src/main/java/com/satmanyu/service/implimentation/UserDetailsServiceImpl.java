package com.satmanyu.service.implimentation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.satmanyu.entity.Admin;
import com.satmanyu.entity.Doctor;
import com.satmanyu.entity.Patient;
import com.satmanyu.repository.AdminRepository;
import com.satmanyu.repository.DoctorRepository;
import com.satmanyu.repository.PatientRepository;

@Service
public class UserDetailsServiceImpl implements  



 UserDetailsService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        // 1️⃣ Doctor table check
        if (doctorRepository.findByEmail(email).isPresent()) {
            Doctor d = doctorRepository.findByEmail(email).get();

            return User.builder()
                    .username(d.getEmail())
                    .password(d.getPassword())
                    .roles("DOCTOR")
                    .build();
        }

        // 2️⃣ Patient table check
        if (patientRepository.findByEmail(email).isPresent()) {
            Patient p = patientRepository.findByEmail(email).get();

            return User.builder()
                    .username(p.getEmail())
                    .password(p.getPassword())
                    .roles("PATIENT")
                    .build();
        }

        // 3️⃣ Admin table check
        if (adminRepository.findByEmail(email).isPresent()) {
            Admin a = adminRepository.findByEmail(email).get();

            return User.builder()
                    .username(a.getEmail())
                    .password(a.getPassword())
                    .roles("ADMIN")
                    .build();
        }

        // 4️⃣ Agar kahin bhi user nahi mila
        throw new UsernameNotFoundException("User not found");
    }
}
