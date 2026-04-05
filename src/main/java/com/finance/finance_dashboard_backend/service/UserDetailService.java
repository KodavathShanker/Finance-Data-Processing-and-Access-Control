package com.finance.finance_dashboard_backend.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface UserDetailService {
	UserDetails loadUserByUsername(String username);
}
