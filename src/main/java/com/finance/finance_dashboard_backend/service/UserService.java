package com.finance.finance_dashboard_backend.service;

import java.util.List;

import com.finance.finance_dashboard_backend.dto.request.UserRequest;
import com.finance.finance_dashboard_backend.dto.response.UserResponse;

public interface UserService {
    
	UserResponse create(UserRequest request);

    List<UserResponse> getAll();

    UserResponse getById(Long id);

    UserResponse update(Long id, UserRequest request);

    void delete(Long id);
  
}
