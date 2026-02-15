package com.satmanyu.dto;

import com.satmanyu.entity.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class PatientRegisterRequestdto {
	
	@NotBlank(message="Name is required")
	private String name;
	
	@NotBlank
	@Size(min =10,max=10)
	private String phone;
	
	@NotBlank
	@Email(message = "invalid email format")
	private String email;
	
	@NotBlank
	@Size(min = 6,message = "password must be atleast 6 chracter")
	private String password;
	
	@NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Gender is required")
    private Gender gender;
    
    @Min(value = 1, message = "Age must be greater than 0")
    private int age;

    private String bloodGroup;
    private String emergencyContact;
	

}
