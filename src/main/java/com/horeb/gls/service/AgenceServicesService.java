package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.AgenceServicesDTO;
import com.horeb.gls.model.AgenceServices;



public interface AgenceServicesService {
	 AgenceServices saveAgenceServices( AgenceServicesDTO  agenceServices);
	    List< AgenceServices> getAllAgenceServices();
	    Optional< AgenceServices> getAgenceServicesById(String id);
	    AgenceServices updateAgenceServices(String id, AgenceServicesDTO agenceServices);
	    void deleteAgenceServices(String id);
}
