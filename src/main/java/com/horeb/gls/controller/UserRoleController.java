package com.horeb.gls.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.horeb.gls.dto.UserRoleDTO;
import com.horeb.gls.model.UserRole;
import com.horeb.gls.service.UserRoleService;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

    private final UserRoleService userRoleService;

    public UserRoleController(UserRoleService userRoleService) {
        this.userRoleService = userRoleService;
    }

    @PostMapping
    public ResponseEntity<UserRole> createUserRole(@RequestBody UserRoleDTO userRoleDTO) {
        return ResponseEntity.ok(userRoleService.saveUserRole(userRoleDTO));
    }

    @GetMapping
    public ResponseEntity<List<UserRole>> getAllUserRoles() {
        return ResponseEntity.ok(userRoleService.getAllUserRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRole> getUserRoleById(@PathVariable String id) {
        return userRoleService.getUserRoleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRole> updateUserRole(@PathVariable String id,
                                                   @RequestBody UserRoleDTO userRoleDTO) {
        return ResponseEntity.ok(userRoleService.updateUserRole(id, userRoleDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserRole(@PathVariable String id) {
        userRoleService.deleteUserRole(id);
        return ResponseEntity.noContent().build();
    }
}
