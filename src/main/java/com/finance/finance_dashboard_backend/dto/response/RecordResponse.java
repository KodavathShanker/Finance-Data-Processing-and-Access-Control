package com.finance.finance_dashboard_backend.dto.response;


import java.time.LocalDate;


import lombok.Builder;





@Builder
public class RecordResponse {
	 	private Long id;
	    private Double amount;
	    private String category;
	    private String type;
	    private LocalDate date;
	    private String description;

	    private Long userId;
	    private String username;
	    
	    
		public RecordResponse() {
			super();
			
		}
		public RecordResponse(Long id, Double amount, String category, String type, LocalDate date, String description,
				Long userId, String username) {
			super();
			this.id = id;
			this.amount = amount;
			this.category = category;
			this.type = type;
			this.date = date;
			this.description = description;
			this.userId = userId;
			this.username = username;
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
		public Long getUserId() {
			return userId;
		}
		public void setUserId(Long userId) {
			this.userId = userId;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
	    
	    
}
