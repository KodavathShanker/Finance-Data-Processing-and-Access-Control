package com.finance.finance_dashboard_backend.service.impl;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.finance_dashboard_backend.dto.response.DashboardResponse;
import com.finance.finance_dashboard_backend.dto.response.RecordResponse;
import com.finance.finance_dashboard_backend.entity.FinancialRecord;
import com.finance.finance_dashboard_backend.repository.FinancialRecordRepository;
import com.finance.finance_dashboard_backend.service.DashboardService;

import lombok.RequiredArgsConstructor;




@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService{

	@Autowired
	private FinancialRecordRepository recordRepo;

	@Override
	public DashboardResponse getSummary() {

	    Double income = recordRepo.getTotalIncome();
	    Double expense = recordRepo.getTotalExpense();

	  
	    Map<String, Double> categoryMap = new HashMap<>();
	    for (Object[] obj : recordRepo.getCategorySummary()) {
	        categoryMap.put((String) obj[0], (Double) obj[1]);
	    }

	  
	    Map<String, Double> monthlyMap = new HashMap<>();
	    for (Object[] obj : recordRepo.getMonthlyTrends()) {
	        monthlyMap.put((String) obj[0], (Double) obj[1]);
	    }

	  
	    Map<String, Double> weeklyMap = new HashMap<>();
	    for (Object[] obj : recordRepo.getWeeklyTrends()) {
	        weeklyMap.put(String.valueOf(obj[0]), (Double) obj[1]);
	    }

	  
	    List<RecordResponse> recentList = new ArrayList<>();

	    List<FinancialRecord> records = recordRepo.findTop5ByOrderByDateDesc();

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

	        recentList.add(res);
	    }

	   
	    DashboardResponse response = new DashboardResponse();

	    response.setTotalIncome(income);
	    response.setTotalExpense(expense);

	   
	    if (income != null && expense != null) {
	        response.setBalance(income - expense);
	    } else {
	        response.setBalance(0.0);
	    }

	    response.setCategorySummary(categoryMap);
	    response.setMonthlyTrends(monthlyMap);
	    response.setWeeklyTrends(weeklyMap);
	    response.setRecentActivities(recentList);

	    return response;
	}
    
}
