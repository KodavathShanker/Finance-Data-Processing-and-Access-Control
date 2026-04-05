package com.finance.finance_dashboard_backend.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.finance_dashboard_backend.dto.request.RoleRequest;
import com.finance.finance_dashboard_backend.dto.response.RoleResponse;
import com.finance.finance_dashboard_backend.entity.Role;
import com.finance.finance_dashboard_backend.repository.RoleRepository;
import com.finance.finance_dashboard_backend.service.RoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService{
	
	@Autowired
	private  RoleRepository roleRepo;

	@Override
	public RoleResponse create(RoleRequest request) {

	    Role role = new Role();

	    role.setName(request.getName());
	    role.setDescription(request.getDescription());

	    Role savedRole = roleRepo.save(role);

	    return map(savedRole);
	}

    @Override
    public List<RoleResponse> getAll() {
        return roleRepo.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    private RoleResponse map(Role role) {

        RoleResponse response = new RoleResponse();

        response.setId(role.getId());
        response.setName(role.getName());
        response.setDescription(role.getDescription());

        return response;
    }
    
    @Override
    public RoleResponse getByName(String name) {

        Role role = roleRepo.findByName(name)
                .orElseThrow(() -> new RuntimeException("Role not found with name: " + name));

        return map(role);
    }

}
