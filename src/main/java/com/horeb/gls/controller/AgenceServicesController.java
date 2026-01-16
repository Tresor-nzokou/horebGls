package com.horeb.gls.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.horeb.gls.dto.AgenceServicesDTO;
import com.horeb.gls.model.AgenceServices;
import com.horeb.gls.service.AgenceServicesService;

@RestController
@RequestMapping("/api/agence-services")
public class AgenceServicesController {

    private final AgenceServicesService agenceServicesService;

    public AgenceServicesController(AgenceServicesService agenceServicesService) {
        this.agenceServicesService = agenceServicesService;
    }

    @PostMapping
    public ResponseEntity<AgenceServices> createAgenceServices(
            @RequestBody AgenceServicesDTO agenceServicesDTO) {
        return ResponseEntity.ok(agenceServicesService.saveAgenceServices(agenceServicesDTO));
    }

    @GetMapping
    public ResponseEntity<List<AgenceServices>> getAllAgenceServices() {
        return ResponseEntity.ok(agenceServicesService.getAllAgenceServices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgenceServices> getAgenceServicesById(@PathVariable String id) {
        return agenceServicesService.getAgenceServicesById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgenceServices> updateAgenceServices(
            @PathVariable String id,
            @RequestBody AgenceServicesDTO agenceServicesDTO) {
        return ResponseEntity.ok(
                agenceServicesService.updateAgenceServices(id, agenceServicesDTO)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgenceServices(@PathVariable String id) {
        agenceServicesService.deleteAgenceServices(id);
        return ResponseEntity.noContent().build();
    }
}

