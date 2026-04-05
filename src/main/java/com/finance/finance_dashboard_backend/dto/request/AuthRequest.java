package com.finance.finance_dashboard_backend.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(name = "AuthRequest", description = "Login request payload")
public class AuthRequest {


	public String username;
    public String password;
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
}
