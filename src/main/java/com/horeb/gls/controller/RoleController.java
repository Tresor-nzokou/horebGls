package com.horeb.gls.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
	import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.horeb.gls.dto.RoleDTO;
import com.horeb.gls.model.Role;
import com.horeb.gls.service.RoleService;

	@RestController
	@RequestMapping("/api/roles")
	public class RoleController {

	    private final RoleService roleService;

	    public RoleController(RoleService roleService) {
	        this.roleService = roleService;
	    }

	    @PostMapping
	    public ResponseEntity<Role> createRole(@RequestBody RoleDTO role) {
	        return ResponseEntity.ok(roleService.saveRole(role));
	    }

	    @GetMapping
	    public ResponseEntity<List<Role>> getAllRoles() {
	        return ResponseEntity.ok(roleService.getAllRoles());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Role> getRoleById(@PathVariable String id) {
	        return roleService.getRoleById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Role> updateRole(@PathVariable String id, @RequestBody RoleDTO role) {
	        return ResponseEntity.ok(roleService.updateRole(id, role));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteRole(@PathVariable String id) {
	        roleService.deleteRole(id);
	        return ResponseEntity.noContent().build();
	    }
}
