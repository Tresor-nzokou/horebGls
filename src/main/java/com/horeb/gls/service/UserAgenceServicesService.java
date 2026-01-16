package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.UserAgenceServicesDTO;
import com.horeb.gls.model.UserAgenceServices;


public interface UserAgenceServicesService {
	 UserAgenceServices saveUserAgenceServices(UserAgenceServicesDTO userAgenceServices);
	    List<UserAgenceServices> getAllUserAgenceServices();
	    Optional<UserAgenceServices> getUserAgenceServicesById(String id);
	    UserAgenceServices updateUserAgenceServices(String id, UserAgenceServicesDTO userAgenceServices);
	    void deleteUserAgenceServices(String id);
}
