package com.horeb.gls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.horeb.gls.model.User;

public interface UserRepository extends JpaRepository<User, String> {
}
