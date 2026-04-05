package com.finance.finance_dashboard_backend.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.finance.finance_dashboard_backend.entity.Role;
import com.finance.finance_dashboard_backend.entity.User;
import com.finance.finance_dashboard_backend.exception.ResourceNotFoundException;
import com.finance.finance_dashboard_backend.repository.UserRepository;
import com.finance.finance_dashboard_backend.service.UserDetailService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CusstomerUserDetailService implements UserDetailService{
	
	
		@Autowired
	    private UserRepository repo;

	    @Override
	    public UserDetails loadUserByUsername(String username)
	            throws ResourceNotFoundException {

	        User user = repo.findByUsername(username)
	                .orElseThrow(() ->
	                        new UsernameNotFoundException("User not found"));

	        return new org.springframework.security.core.userdetails.User(
	                user.getUsername(),          
	                user.getPassword(),          
	                getAuthorities(user.getRoles()) 
	        );
	    }

	  
	    private Collection<? extends GrantedAuthority> getAuthorities(Set<Role> role) {

	        List<GrantedAuthority> authorities = new ArrayList<>();

	        
	        authorities.add(new SimpleGrantedAuthority("ROLE_" + role));

	        return authorities;
	    }
}
