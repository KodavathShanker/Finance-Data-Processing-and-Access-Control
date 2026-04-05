package com.finance.finance_dashboard_backend.dto.response;


import java.util.List;
import java.util.Map;

import lombok.Builder;




@Builder
public class DashboardResponse {
	
	private Double totalIncome;
    private Double totalExpense;
    private Double balance;

   
    private Map<String, Double> categorySummary;

   
    private Map<String, Double> monthlyTrends;
	 
 
    private Map<String, Double> weeklyTrends;
    

    public DashboardResponse() {
		super();
		
	}

	public DashboardResponse(Double totalIncome, Double totalExpense, Double balance,
			Map<String, Double> categorySummary, Map<String, Double> monthlyTrends, Map<String, Double> weeklyTrends,
			List<RecordResponse> recentActivities) {
		super();
		this.totalIncome = totalIncome;
		this.totalExpense = totalExpense;
		this.balance = balance;
		this.categorySummary = categorySummary;
		this.monthlyTrends = monthlyTrends;
		this.weeklyTrends = weeklyTrends;
		this.recentActivities = recentActivities;
	}

	private List<RecordResponse> recentActivities;
	public Double getTotalIncome() {
		return totalIncome;
	}

	public void setTotalIncome(Double totalIncome) {
		this.totalIncome = totalIncome;
	}

	public Double getTotalExpense() {
		return totalExpense;
	}

	public void setTotalExpense(Double totalExpense) {
		this.totalExpense = totalExpense;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public Map<String, Double> getCategorySummary() {
		return categorySummary;
	}

	public void setCategorySummary(Map<String, Double> categorySummary) {
		this.categorySummary = categorySummary;
	}

	public Map<String, Double> getMonthlyTrends() {
		return monthlyTrends;
	}

	public void setMonthlyTrends(Map<String, Double> monthlyTrends) {
		this.monthlyTrends = monthlyTrends;
	}

	public Map<String, Double> getWeeklyTrends() {
		return weeklyTrends;
	}

	public void setWeeklyTrends(Map<String, Double> weeklyTrends) {
		this.weeklyTrends = weeklyTrends;
	}

	public List<RecordResponse> getRecentActivities() {
		return recentActivities;
	}

	public void setRecentActivities(List<RecordResponse> recentActivities) {
		this.recentActivities = recentActivities;
	}

	public static Object builder() {
		
		return null;
	}

	
}
