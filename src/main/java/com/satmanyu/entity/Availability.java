package com.satmanyu.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "availability")
@Data
public class Availability {
	
	private static long duration = 30;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 
    private LocalDate date;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime startTime;
    @JsonFormat(pattern = "HH:mm")
    private LocalTime endTime;
    
    private Boolean isBooked = false;
    
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

	public static long getDurationMinutes() {
		// TODO Auto-generated method stub
		return duration;
	}
    
    
    
}

