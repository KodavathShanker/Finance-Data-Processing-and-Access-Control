package com.finance.finance_dashboard_backend.dto.response;

import lombok.Builder;

@Builder
public class RoleResponse {
	private Long id;
    private String name;
    private String description;
    
	public RoleResponse() {
		super();
		
	}
	public RoleResponse(Long id, String name, String description) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
    
}
