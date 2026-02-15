package com.satmanyu.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class DoctorRegisterRequestDto {
	 @NotBlank
	    private String name;

	    @Email
	    private String email;

	    @NotBlank
	    private String password;

	    @NotBlank
	    private String phone;

	    @NotBlank
	    private String department;

	    @NotBlank
	    private String specialization;

	    @NotNull
	    private Integer experienceYears;

	    @NotNull
	    private Double feesPerConsult;
	    @NotNull
	    private String clinicAddress;
	    @NotNull
	    private String city;

}
