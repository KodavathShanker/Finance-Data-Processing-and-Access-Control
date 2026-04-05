package com.finance.finance_dashboard_backend.service;

import java.util.List;

import com.finance.finance_dashboard_backend.dto.request.RoleRequest;
import com.finance.finance_dashboard_backend.dto.response.RoleResponse;

public interface RoleService {
	RoleResponse create(RoleRequest request);

    List<RoleResponse> getAll();
    RoleResponse getByName(String name);
}
