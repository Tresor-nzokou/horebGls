package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.UserRoleDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Role;
import com.horeb.gls.model.User;
import com.horeb.gls.model.UserRole;
import com.horeb.gls.repository.RoleRepository;
import com.horeb.gls.repository.UserRepository;
import com.horeb.gls.repository.UserRoleRepository;
import com.horeb.gls.service.UserRoleService;

@Service
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRoleRepository userRoleRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserRoleServiceImpl(UserRoleRepository userRoleRepository,
                               UserRepository userRepository,
                               RoleRepository roleRepository) {
        this.userRoleRepository = userRoleRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public UserRole saveUserRole(UserRoleDTO dto) {

        UserRole userRole = new UserRole();

        userRole.setUserRoleId(UUID.randomUUID().toString());
        userRole.setDateCreation(LocalDateTime.now());
        userRole.setDateModification(null);
        userRole.setDateAttribution(dto.getDateAttribution());
        userRole.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        // Load related entities
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));

        Role role = roleRepository.findById(dto.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + dto.getRoleId()));

        userRole.setUser(user);
        userRole.setRole(role);

        return userRoleRepository.save(userRole);
    }

    @Override
    public List<UserRole> getAllUserRoles() {
        return userRoleRepository.findAll();
    }

    @Override
    public Optional<UserRole> getUserRoleById(String id) {
        return userRoleRepository.findById(id);
    }

    @Override
    public UserRole updateUserRole(String id, UserRoleDTO dto) {

        return userRoleRepository.findById(id)
                .map(existingUserRole -> {

                    existingUserRole.setDateAttribution(dto.getDateAttribution());
                    existingUserRole.setDateModification(LocalDateTime.now());
                    existingUserRole.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());

                    // Update related entities
                    User user = userRepository.findById(dto.getUserId())
                            .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));

                    Role role = roleRepository.findById(dto.getRoleId())
                            .orElseThrow(() -> new RuntimeException("Role not found with id: " + dto.getRoleId()));

                    existingUserRole.setUser(user);
                    existingUserRole.setRole(role);

                    return userRoleRepository.save(existingUserRole);

                }).orElseThrow(() -> new RuntimeException("UserRole not found with id: " + id));
    }

    @Override
    public void deleteUserRole(String id) {

        if (!userRoleRepository.existsById(id)) {
            throw new RuntimeException("UserRole not found with id: " + id);
        }

        userRoleRepository.deleteById(id);
    }
}
