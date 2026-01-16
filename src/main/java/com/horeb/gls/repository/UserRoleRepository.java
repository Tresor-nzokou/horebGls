package com.horeb.gls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.horeb.gls.model.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, String>  {

}
