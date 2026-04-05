package com.finance.finance_dashboard_backend.dto.request;

import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public class UserRequest {
	
	@NotBlank(message = "Username is required")
    private String username;
	@NotBlank(message = "Password is required")
    private String password;

   
    private Set<Long> roleIds;
    

	public UserRequest() {
		super();
		
	}

	public UserRequest(String username, String password, Set<Long> roleIds) {
		super();
		this.username = username;
		this.password = password;
		this.roleIds = roleIds;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<Long> getRoleIds() {
		return roleIds;
	}

	public void setRoleIds(Set<Long> roleIds) {
		this.roleIds = roleIds;
	}
    
	}
