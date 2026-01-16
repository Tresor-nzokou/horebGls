package com.horeb.gls.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.horeb.gls.dto.UserDTO;
import com.horeb.gls.model.User;
import com.horeb.gls.service.UserService;


@RestController
@RequestMapping("/api/users")
public class UserController {
	 private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }
	    
	    @PostMapping
	    public ResponseEntity<User> createRole(@RequestBody UserDTO user) {
	        return ResponseEntity.ok(userService.saveUser(user));
	    }

	    @GetMapping
	    public ResponseEntity<List<User>> getAllUsers() {
	        return ResponseEntity.ok(userService.getAllUsers());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<User> getRoleById(@PathVariable String id) {
	        return userService.getUserById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }
	    @PutMapping("/{id}")
	    public ResponseEntity<User> updateUser(@PathVariable String id, @RequestBody UserDTO user) {
	        return ResponseEntity.ok(userService.updateUser(id, user));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
	        userService.deleteUser(id);
	        return ResponseEntity.noContent().build();
	    }
}
