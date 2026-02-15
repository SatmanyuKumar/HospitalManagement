package com.satmanyu.dto;


import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class DoctorResponseDto {
	

    private String jwtToken;
    private Long id;

}
