package com.finance.finance_dashboard_backend.entity;


import java.time.LocalDate;


import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Builder;




@Entity
@Table(name = "financial_records")
@Builder
public class FinancialRecord {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String category; 

    private String type; 

    private LocalDate date;

    private String description;

    // Who created the record
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    

	public FinancialRecord() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FinancialRecord(Long id, Double amount, String category, String type, LocalDate date, String description,
			User user) {
		super();
		this.id = id;
		this.amount = amount;
		this.category = category;
		this.type = type;
		this.date = date;
		this.description = description;
		this.user = user;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
    
    
}
