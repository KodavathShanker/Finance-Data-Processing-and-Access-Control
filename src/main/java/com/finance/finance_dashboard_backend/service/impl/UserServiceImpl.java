package com.finance.finance_dashboard_backend.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.finance.finance_dashboard_backend.dto.request.UserRequest;
import com.finance.finance_dashboard_backend.dto.response.UserResponse;
import com.finance.finance_dashboard_backend.entity.Role;
import com.finance.finance_dashboard_backend.entity.User;
import com.finance.finance_dashboard_backend.repository.RoleRepository;
import com.finance.finance_dashboard_backend.repository.UserRepository;
import com.finance.finance_dashboard_backend.service.UserService;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepo;
	@Autowired
    private RoleRepository roleRepo;

	@Override
	public UserResponse create(UserRequest request) {

	    if (userRepo.existsByUsername(request.getUsername())) {
	        throw new RuntimeException("Username already exists");
	    }

	   
	    Set<Role> roles = request.getRoleIds().stream()
	            .map(id -> roleRepo.findById(id)
	                    .orElseThrow(() -> new RuntimeException("Role not found")))
	            .collect(Collectors.toSet());

	 
	    User user = new User();
	    user.setUsername(request.getUsername());
	    user.setPassword(request.getPassword());
	    user.setRoles(roles);

	  
	    User savedUser = userRepo.save(user);

	    return mapToResponse(savedUser);
	}

    @Override
    public List<UserResponse> getAll() {
        return userRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public UserResponse getById(Long id) {
        return mapToResponse(userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found")));
    }

    @Override
    public UserResponse update(Long id, UserRequest request) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        Set<Role> roles = request.getRoleIds().stream()
                .map(rid -> roleRepo.findById(rid)
                        .orElseThrow(() -> new RuntimeException("Role not found")))
                .collect(Collectors.toSet());

        user.setRoles(roles);

        return mapToResponse(userRepo.save(user));
    }

    @Override
    public void delete(Long id) {
        userRepo.deleteById(id);
    }

    private UserResponse mapToResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setRoles(
                user.getRoles()
                        .stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet())
        );

        return response;
    }
   
  
}
