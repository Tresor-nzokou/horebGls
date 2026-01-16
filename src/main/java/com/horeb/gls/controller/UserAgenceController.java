package com.horeb.gls.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.horeb.gls.dto.UserAgenceDTO;
import com.horeb.gls.model.UserAgence;
import com.horeb.gls.service.UserAgenceService;

@RestController
@RequestMapping("/api/user-agences")
public class UserAgenceController {

    private final UserAgenceService userAgenceService;

    public UserAgenceController(UserAgenceService userAgenceService) {
        this.userAgenceService = userAgenceService;
    }

    @PostMapping
    public ResponseEntity<UserAgence> createUserAgence(
            @RequestBody UserAgenceDTO userAgenceDTO) {
        return ResponseEntity.ok(
                userAgenceService.saveUserAgence(userAgenceDTO)
        );
    }

    @GetMapping
    public ResponseEntity<List<UserAgence>> getAllUserAgences() {
        return ResponseEntity.ok(
                userAgenceService.getAllUserAgences()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAgence> getUserAgenceById(
            @PathVariable String id) {
        return userAgenceService.getUserAgenceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserAgence> updateUserAgence(
            @PathVariable String id,
            @RequestBody UserAgenceDTO userAgenceDTO) {
        return ResponseEntity.ok(
                userAgenceService.updateUserAgence(id, userAgenceDTO)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserAgence(
            @PathVariable String id) {
        userAgenceService.deleteUserAgence(id);
        return ResponseEntity.noContent().build();
    }
}
