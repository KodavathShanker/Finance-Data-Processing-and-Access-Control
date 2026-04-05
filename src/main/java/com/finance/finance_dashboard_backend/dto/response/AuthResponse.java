package com.finance.finance_dashboard_backend.dto.response;

public class AuthResponse {
	private String token;
    private String username;
    private String role;
    
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getUsername() {
		return username;
	}
	public AuthResponse() {
		super();
	
	}
	public AuthResponse(String token, String username, String role) {
		super();
		this.token = token;
		this.username = username;
		this.role = role;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
}	
