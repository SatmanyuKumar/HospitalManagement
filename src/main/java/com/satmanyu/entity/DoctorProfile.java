package com.satmanyu.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "doctor_profiles")
@Data
public class DoctorProfile {
	 @Id
	    private Long id;  // SAME as Doctor.id

	    @OneToOne
	    @MapsId
	    @JoinColumn(name = "doctor_id")
	    private Doctor doctor;

    private String position;
    private String department;
    private Double feesPerConsult;
    private String clinicAddress;
    private Integer experienceYears;
    private Double rating = 0.0;
    private String specialization;
    private String city;
}
