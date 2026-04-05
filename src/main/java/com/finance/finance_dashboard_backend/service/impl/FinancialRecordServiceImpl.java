package com.finance.finance_dashboard_backend.service.impl;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.finance.finance_dashboard_backend.dto.request.RecordRequest;
import com.finance.finance_dashboard_backend.dto.response.RecordResponse;
import com.finance.finance_dashboard_backend.entity.FinancialRecord;
import com.finance.finance_dashboard_backend.entity.User;

import com.finance.finance_dashboard_backend.repository.FinancialRecordRepository;
import com.finance.finance_dashboard_backend.repository.UserRepository;
import com.finance.finance_dashboard_backend.service.FinancialRecordService;


import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class FinancialRecordServiceImpl implements FinancialRecordService {
	
	 @Autowired
	 private FinancialRecordRepository recordRepo;
	 @Autowired
	 private UserRepository userRepo;

	 @Override
	 public RecordResponse create(RecordRequest req) {

	     User user = userRepo.findById(req.getUserId())
	             .orElseThrow(() -> new RuntimeException("User not found"));

	     FinancialRecord record = new FinancialRecord();

	     record.setAmount(req.getAmount());
	     record.setCategory(req.getCategory());
	     record.setType(req.getType());
	     record.setDate(req.getDate());
	     record.setDescription(req.getDescription());
	     record.setUser(user);

	     FinancialRecord savedRecord = recordRepo.save(record);

	     return map(savedRecord);
	 }

	    @Override
	    public List<RecordResponse> getAll() {
	        return recordRepo.findAll().stream().map(this::map).toList();
	    }

	    @Override
	    public RecordResponse getById(Long id) {
	        return map(recordRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Record not found")));
	    }

	    @Override
	    public RecordResponse update(Long id, RecordRequest req) {

	        FinancialRecord record = recordRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Record not found"));

	        record.setAmount(req.getAmount());
	        record.setCategory(req.getCategory());
	        record.setType(req.getType());
	        record.setDate(req.getDate());
	        record.setDescription(req.getDescription());

	        return map(recordRepo.save(record));
	    }

	    @Override
	    public void delete(Long id) {
	        recordRepo.deleteById(id);
	    }

	    private RecordResponse map(FinancialRecord r) {

	        RecordResponse response = new RecordResponse();

	        response.setId(r.getId());
	        response.setAmount(r.getAmount());
	        response.setCategory(r.getCategory());
	        response.setType(r.getType());
	        response.setDate(r.getDate());
	        response.setDescription(r.getDescription());

	      
	        if (r.getUser() != null) {
	            response.setUserId(r.getUser().getId());
	            response.setUsername(r.getUser().getUsername());
	        }

	        return response;
	    }
	    
	    @Override
	    public List<RecordResponse> getByDateRange(LocalDate start, LocalDate end) {

	        List<FinancialRecord> records = recordRepo.findByDateBetween(start, end);

	        return mapList(records);
	    }

	    @Override
	    public List<RecordResponse> getByCategory(String category) {

	        List<FinancialRecord> records = recordRepo.findByCategory(category);

	        return mapList(records);
	    }

	    @Override
	    public List<RecordResponse> getByType(String type) {

	        List<FinancialRecord> records = recordRepo.findByType(type);

	        return mapList(records);
	    }
	    
	    private List<RecordResponse> mapList(List<FinancialRecord> records) {

	        List<RecordResponse> list = new ArrayList<>();

	        for (FinancialRecord r : records) {

	            RecordResponse res = new RecordResponse();

	            res.setId(r.getId());
	            res.setAmount(r.getAmount());
	            res.setCategory(r.getCategory());
	            res.setType(r.getType());
	            res.setDate(r.getDate());
	            res.setDescription(r.getDescription());

	            if (r.getUser() != null) {
	                res.setUserId(r.getUser().getId());
	                res.setUsername(r.getUser().getUsername());
	            }

	            list.add(res);
	        }

	        return list;
	    }


    

  
    
}

