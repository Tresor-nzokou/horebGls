package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.UserAgenceDTO;
import com.horeb.gls.model.UserAgence;


public interface UserAgenceService {
	 UserAgence saveUserAgence(UserAgenceDTO userAgence);
	    List<UserAgence> getAllUserAgences();
	    Optional<UserAgence> getUserAgenceById(String id);
	    UserAgence updateUserAgence(String id, UserAgenceDTO userAgence);
	    void deleteUserAgence(String id);
}
