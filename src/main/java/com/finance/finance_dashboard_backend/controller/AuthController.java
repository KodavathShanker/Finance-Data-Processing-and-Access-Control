package com.finance.finance_dashboard_backend.controller;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_dashboard_backend.dto.request.AuthRequest;
import com.finance.finance_dashboard_backend.dto.request.UserRequest;
import com.finance.finance_dashboard_backend.dto.response.UserResponse;
import com.finance.finance_dashboard_backend.security.JwtUtil;
import com.finance.finance_dashboard_backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "User registration and authentication APIs")
@RequiredArgsConstructor
public class AuthController {

	 @Autowired
	private UserService userService;
	 @Autowired
	 private JwtUtil jwtUtil;
	 
	 private AuthenticationManager authenticationManager;

   
	@Operation(summary = "Register a new user")
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest request) {

        UserResponse response = userService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
	@Operation(summary = "User Login after registration")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtUtil.generateToken(request.getUsername());

        return ResponseEntity.ok(Map.of("token", token));
    }
}
