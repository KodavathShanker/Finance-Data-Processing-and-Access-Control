package com.finance.finance_dashboard_backend.controller;


import java.time.LocalDate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_dashboard_backend.dto.request.RecordRequest;
import com.finance.finance_dashboard_backend.dto.response.RecordResponse;

import com.finance.finance_dashboard_backend.service.FinancialRecordService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/Finance-records")
@Tag(name = "Financial Records", description = "CRUD operations for financial records")
@RequiredArgsConstructor
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

   
    @PostMapping
    public ResponseEntity<RecordResponse> create(@Valid @RequestBody RecordRequest req) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(req));
    }

  
    @GetMapping
    public ResponseEntity<List<RecordResponse>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<RecordResponse> getById(@PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

  
    @PutMapping("/{id}")
    public ResponseEntity<RecordResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody RecordRequest req) {

        return ResponseEntity.ok(service.update(id, req));
    }

   
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

    	service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    
    @GetMapping("/filter/date")
    public ResponseEntity<List<RecordResponse>> getByDateRange(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {

        List<RecordResponse> response = service.getByDateRange(start, end);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Filter records by category")  
    @GetMapping("/filter/category")
    public ResponseEntity<List<RecordResponse>> getByCategory(
            @RequestParam String category) {

        List<RecordResponse> response = service.getByCategory(category);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Filter records by type (INCOME / EXPENSE)")
    @GetMapping("/filter/type")
    public ResponseEntity<List<RecordResponse>> getByType(
            @RequestParam String type) {

        List<RecordResponse> response = service.getByType(type);

        return ResponseEntity.ok(response);
    }
   }

