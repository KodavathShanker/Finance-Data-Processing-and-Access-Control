package com.finance.finance_dashboard_backend.service;

import java.time.LocalDate;
import java.util.List;



import com.finance.finance_dashboard_backend.dto.request.RecordRequest;
import com.finance.finance_dashboard_backend.dto.response.RecordResponse;

public interface FinancialRecordService {

  
    
	RecordResponse create(RecordRequest request);

    List<RecordResponse> getAll();

    RecordResponse getById(Long id);

    RecordResponse update(Long id, RecordRequest request);

    void delete(Long id);
    
    List<RecordResponse> getByDateRange(LocalDate start, LocalDate end);

    List<RecordResponse> getByCategory(String category);

    List<RecordResponse> getByType(String type);
    
}
