package com.finance.finance_dashboard_backend.dto.request;


import java.time.LocalDate;


import jakarta.validation.constraints.NotNull;
import lombok.Builder;


@Builder
public class RecordRequest {
	
	@NotNull
	private Double amount;
	@NotNull
    private String category;
	@NotNull
    private String type; 
	@NotNull
    private LocalDate date;
	@NotNull
    private String description;
	@NotNull
    private Long userId;
	

    
	public RecordRequest() {
		super();
		
	}

	public RecordRequest(Double amount, String category, String type, LocalDate date, String description, Long userId) {
		super();
		this.amount = amount;
		this.category = category;
		this.type = type;
		this.date = date;
		this.description = description;
		this.userId = userId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
    
    
}
