package com.satmanyu.dto;

import lombok.Data;

@Data
public class DoctorDto {
	
	private Long id;
    private String name;
    private String department;
    private String city;
    private double feesPerConsult;
    private int experienceYears;
    private String specialization;

}
