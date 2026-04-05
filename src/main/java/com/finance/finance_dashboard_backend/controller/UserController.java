package com.finance.finance_dashboard_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_dashboard_backend.dto.request.UserRequest;

import com.finance.finance_dashboard_backend.dto.response.UserResponse;

import com.finance.finance_dashboard_backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "APIs for managing users")
@RequiredArgsConstructor
public class UserController {
	
	 @Autowired
	 private UserService userService;
	 
	
	 	@Operation(summary = "Create a new user")
	    @PostMapping
	    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest req) {

	        return ResponseEntity.status(HttpStatus.CREATED)
	                .body(userService.create(req));
	    }

	 	@Operation(summary = "Get all users")
	    @GetMapping
	    public ResponseEntity<List<UserResponse>> getAll() {

	        return ResponseEntity.ok(userService.getAll());
	    }

	 	@Operation(summary = "Get user by ID")
	    @GetMapping("/{id}")
	    public ResponseEntity<UserResponse> getById(@PathVariable Long id) {

	        return ResponseEntity.ok(userService.getById(id));
	    }
	 	
	 	@Operation(summary = "Update user details")
	    @PutMapping("/{id}")
	    public ResponseEntity<UserResponse> update(
	            @PathVariable Long id,
	            @Valid @RequestBody UserRequest req) {

	        return ResponseEntity.ok(userService.update(id, req));
	    }

	 	@Operation(summary = "Delete user")
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {

	        userService.delete(id);
	        return ResponseEntity.noContent().build();
	    }
}
