package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.ServicesDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Services;
import com.horeb.gls.repository.ServicesRepository;
import com.horeb.gls.service.ServicesService;

@Service
public class ServicesServiceImpl implements ServicesService {

    private final ServicesRepository servicesRepository;

    public ServicesServiceImpl(ServicesRepository servicesRepository) {
        this.servicesRepository = servicesRepository;
    }

    @Override
    public Services saveServices(ServicesDTO dto) {
        Services service = new Services();
        service.setServiceId(UUID.randomUUID().toString());
        service.setCodeService(dto.getCodeService());
        service.setNom(dto.getNom());
        service.setDescription(dto.getDescription());
        service.setStatusService(dto.getStatusService());
        service.setCategory(dto.getCategory());
        service.setFraisService(dto.getFraisService());
        service.setDateCreation(LocalDateTime.now());
        service.setDateModification(null);
        service.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        return servicesRepository.save(service);
    }

    @Override
    public List<Services> getAllServices() {
        return servicesRepository.findAll();
    }

    @Override
    public Optional<Services> getServicesById(String id) {
        return servicesRepository.findById(id);
    }

    @Override
    public Services updateServices(String id, ServicesDTO dto) {
        return servicesRepository.findById(id)
                .map(existingService -> {
                    existingService.setCodeService(dto.getCodeService());
                    existingService.setNom(dto.getNom());
                    existingService.setDescription(dto.getDescription());
                    existingService.setStatusService(dto.getStatusService());
                    existingService.setCategory(dto.getCategory());
                    existingService.setFraisService(dto.getFraisService());
                    existingService.setDateModification(LocalDateTime.now());
                    existingService.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());
                    return servicesRepository.save(existingService);
                })
                .orElseThrow(() -> new RuntimeException("Service non trouvé avec id: " + id));
    }

    @Override
    public void deleteServices(String id) {
        if (!servicesRepository.existsById(id)) {
            throw new RuntimeException("Service non trouvé avec id: " + id);
        }
        servicesRepository.deleteById(id);
    }
}
