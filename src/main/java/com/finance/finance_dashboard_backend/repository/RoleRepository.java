package com.finance.finance_dashboard_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finance.finance_dashboard_backend.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

 
    Optional<Role> findByName(String name);
}


