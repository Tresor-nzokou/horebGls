package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.UserDTO;
import com.horeb.gls.model.User;


public interface UserService {

	
	 User saveUser(UserDTO user);
	    List<User> getAllUsers();
	    Optional<User> getUserById(String id);
	    User updateUser(String id, UserDTO user);
	    void deleteUser(String id);
}
