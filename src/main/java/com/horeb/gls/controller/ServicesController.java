package com.horeb.gls.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.horeb.gls.dto.ServicesDTO;
import com.horeb.gls.model.Services;
import com.horeb.gls.service.ServicesService;

@RestController
@RequestMapping("/api/services")
public class ServicesController {

    private final ServicesService servicesService;

    public ServicesController(ServicesService servicesService) {
        this.servicesService = servicesService;
    }

    @PostMapping
    public ResponseEntity<Services> createService(@RequestBody ServicesDTO service) {
        return ResponseEntity.ok(servicesService.saveServices(service));
    }

    @GetMapping
    public ResponseEntity<List<Services>> getAllServices() {
        return ResponseEntity.ok(servicesService.getAllServices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Services> getServiceById(@PathVariable String id) {
        return servicesService.getServicesById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Services> updateService(@PathVariable String id, @RequestBody ServicesDTO service) {
        return ResponseEntity.ok(servicesService.updateServices(id, service));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable String id) {
        servicesService.deleteServices(id);
        return ResponseEntity.noContent().build();
    }
}
