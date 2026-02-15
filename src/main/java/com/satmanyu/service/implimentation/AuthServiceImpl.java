package com.satmanyu.service.implimentation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.satmanyu.dto.LoginRequestDto;
import com.satmanyu.dto.LoginResponseDto;
import com.satmanyu.entity.Role;
import com.satmanyu.security.JwtUtil;
import com.satmanyu.service.AuthService;


@Transactional
@Service
public class AuthServiceImpl implements AuthService {
	


    
    
   
    
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private AuthenticationManager authenticationManager;

	

	

	@Override
	public LoginResponseDto login(LoginRequestDto login) {


		
		 Authentication authentication =
			        authenticationManager.authenticate(
			            new UsernamePasswordAuthenticationToken(
			                login.getEmail(),
			                login.getPassword()
			            )
			        );

			    if(authentication.isAuthenticated()){
			        String token = jwtUtil.generateToken(
			                login.getEmail(),
			                login.getRole()
			        );
			        return new LoginResponseDto(
			                token,
			                Role.valueOf(login.getRole().toUpperCase())
			        );
			    }

		
		
		
		
		
		throw new RuntimeException("Invalid Credentials");
	}


	

	
	
	
	

	




}
