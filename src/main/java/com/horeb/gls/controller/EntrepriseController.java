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

import com.horeb.gls.dto.EntrepriseDTO;
import com.horeb.gls.model.Entreprise;
import com.horeb.gls.service.EntrepriseService;


@RestController
@RequestMapping("/api/entreprise")

public class EntrepriseController {

	private final EntrepriseService entrepriseService;

    public EntrepriseController(EntrepriseService entrepriseService) {
        this.entrepriseService = entrepriseService;
    }
    @PostMapping
    public ResponseEntity<Entreprise> createAgence(@RequestBody EntrepriseDTO entreprise) {
    	return ResponseEntity.ok(entrepriseService.saveEntreprise(entreprise));
    }

    @GetMapping
    public ResponseEntity<List<Entreprise>> getAllEntreprise() {
        return ResponseEntity.ok(entrepriseService.getAllEntreprise());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Entreprise> getEntrepriseById(@PathVariable String id) {
        return entrepriseService.getEntrepriseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Entreprise> updateEntreprise(@PathVariable String id, @RequestBody EntrepriseDTO entreprise) {
        return ResponseEntity.ok(entrepriseService.updateEntreprise(id, entreprise));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntreprise(@PathVariable String id) {
    	entrepriseService.deleteEntreprise(id);
        return ResponseEntity.noContent().build();
    }
}
