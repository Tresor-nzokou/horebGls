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

import com.horeb.gls.dto.AgenceDTO;
import com.horeb.gls.model.Agence;
import com.horeb.gls.service.AgenceService;


@RestController
@RequestMapping("/api/agence")
public class AgenceController {

	private final AgenceService agenceService;

    public AgenceController(AgenceService agenceService) {
        this.agenceService = agenceService;
    }
    @PostMapping
    public ResponseEntity<Agence> createAgence(@RequestBody AgenceDTO agence) {
        return ResponseEntity.ok(agenceService.saveAgence(agence));
    }
    @GetMapping
    public ResponseEntity<List<Agence>> getAllAgences() {
        return ResponseEntity.ok(agenceService.getAllAgence());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Agence> getAgenceById(@PathVariable String id) {
        return agenceService.getAgenceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

@PutMapping("/{id}")
public ResponseEntity<Agence> updateAgence(@PathVariable String id, @RequestBody AgenceDTO agence) {
    return ResponseEntity.ok(agenceService.updateAgence(id, agence));
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteAgence(@PathVariable String id) {
    agenceService.deleteAgence(id);
    return ResponseEntity.noContent().build();
}

}
