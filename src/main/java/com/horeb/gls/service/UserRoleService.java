package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.UserRoleDTO;
import com.horeb.gls.model.UserRole;


public interface UserRoleService {
	 UserRole saveUserRole(UserRoleDTO userRole);
	    List<UserRole> getAllUserRoles();
	    Optional<UserRole> getUserRoleById(String id);
	    UserRole updateUserRole(String id, UserRoleDTO userRole);
	    void deleteUserRole(String id);
}
