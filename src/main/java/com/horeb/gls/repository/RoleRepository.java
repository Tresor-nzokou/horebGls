package com.horeb.gls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.horeb.gls.model.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
}

