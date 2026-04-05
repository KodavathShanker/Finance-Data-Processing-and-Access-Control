package com.finance.finance_dashboard_backend.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.finance.finance_dashboard_backend.dto.request.AuthRequest;
import com.finance.finance_dashboard_backend.dto.response.AuthResponse;
import com.finance.finance_dashboard_backend.security.JwtUtil;


@Service
public class AuthService {
	
	@Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse login(AuthRequest request) {

      
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );

       
        String token = jwtUtil.generateToken(request.getUsername());

        
        return new AuthResponse(token, request.getUsername(), "USER");
    }

}
