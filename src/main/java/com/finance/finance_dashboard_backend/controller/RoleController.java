package com.finance.finance_dashboard_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_dashboard_backend.dto.request.RoleRequest;
import com.finance.finance_dashboard_backend.dto.response.RoleResponse;
import com.finance.finance_dashboard_backend.service.RoleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/roles")
@Tag(name = "Role Management", description = "APIs for managing roles")
@RequiredArgsConstructor
public class RoleController {

	 @Autowired
	 private RoleService roleService;

	  
	    @Operation(summary = "Create a new role")
	    @PostMapping
	    public ResponseEntity<RoleResponse> create(@Valid @RequestBody RoleRequest request) {

	        RoleResponse response = roleService.create(request);

	        return ResponseEntity.status(HttpStatus.CREATED).body(response);
	    }

	    @Operation(summary = "Get all roles")
	    @GetMapping
	    public ResponseEntity<List<RoleResponse>> getAll() {

	        List<RoleResponse> roles = roleService.getAll();

	        return ResponseEntity.ok(roles);
	    }
	    
	    @Operation(summary = "Get all roles")
	    @GetMapping("/name/{name}")
	    public ResponseEntity<RoleResponse> getByName(@PathVariable String name) {

	        RoleResponse response = roleService.getByName(name);

	        return ResponseEntity.ok(response);
	    }
	    
}