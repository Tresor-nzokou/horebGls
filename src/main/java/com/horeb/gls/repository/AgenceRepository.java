package com.horeb.gls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.horeb.gls.model.Agence;

public interface AgenceRepository extends JpaRepository<Agence, String> {
    }