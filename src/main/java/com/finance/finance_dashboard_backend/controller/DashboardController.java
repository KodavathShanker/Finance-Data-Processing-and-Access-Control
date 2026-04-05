package com.finance.finance_dashboard_backend.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_dashboard_backend.dto.response.DashboardResponse;
import com.finance.finance_dashboard_backend.service.DashboardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/dashboard")
@Tag(name = "Dashboard", description = "APIs for dashboard summary and insights")
@RequiredArgsConstructor
public class DashboardController {
	
	@Autowired
	private  DashboardService service;

	@Operation(summary = "Get dashboard summary (income, expense, trends, recent activity. etc)")
    @GetMapping("/summary")
    public ResponseEntity<DashboardResponse> getSummary() {

        return ResponseEntity.ok(service.getSummary());
    }
 
}
	

