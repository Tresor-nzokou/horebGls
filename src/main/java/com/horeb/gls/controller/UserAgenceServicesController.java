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

import com.horeb.gls.dto.UserAgenceServicesDTO;
import com.horeb.gls.model.UserAgenceServices;
import com.horeb.gls.service.UserAgenceServicesService;

@RestController
@RequestMapping("/api/user-agence-services")
public class UserAgenceServicesController {

    private final UserAgenceServicesService userAgenceServicesService;

    public UserAgenceServicesController(UserAgenceServicesService userAgenceServicesService) {
        this.userAgenceServicesService = userAgenceServicesService;
    }

    @PostMapping
    public ResponseEntity<UserAgenceServices> createUserAgenceServices(
            @RequestBody UserAgenceServicesDTO userAgenceServices) {

        return ResponseEntity.ok(
                userAgenceServicesService.saveUserAgenceServices(userAgenceServices));
    }

    @GetMapping
    public ResponseEntity<List<UserAgenceServices>> getAllUserAgenceServices() {
        return ResponseEntity.ok(
                userAgenceServicesService.getAllUserAgenceServices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAgenceServices> getUserAgenceServicesById(
            @PathVariable String id) {

        return userAgenceServicesService.getUserAgenceServicesById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserAgenceServices> updateUserAgenceServices(
            @PathVariable String id,
            @RequestBody UserAgenceServicesDTO userAgenceServices) {

        return ResponseEntity.ok(
                userAgenceServicesService.updateUserAgenceServices(id, userAgenceServices));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserAgenceServices(@PathVariable String id) {

        userAgenceServicesService.deleteUserAgenceServices(id);
        return ResponseEntity.noContent().build();
    }
}

