package com.horeb.gls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.horeb.gls.model.Client;
public interface ClientRepository extends JpaRepository<Client, String>{

}
