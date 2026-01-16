package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.ServicesDTO;
import com.horeb.gls.model.Services;


public interface ServicesService {
	Services saveServices(ServicesDTO services);
    List<Services> getAllServices();
    Optional<Services> getServicesById(String id);
    Services updateServices(String id, ServicesDTO Services);
    void deleteServices(String id);
}
