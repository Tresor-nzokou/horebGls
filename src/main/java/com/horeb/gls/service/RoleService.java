package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.RoleDTO;
import com.horeb.gls.model.Role;

public interface RoleService {
    Role saveRole(RoleDTO role);
    List<Role> getAllRoles();
    Optional<Role> getRoleById(String id);
    Role updateRole(String id, RoleDTO role);
    void deleteRole(String id);
}
