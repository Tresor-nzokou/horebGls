package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.AgenceServicesDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Agence;
import com.horeb.gls.model.AgenceServices;
import com.horeb.gls.model.Services;
import com.horeb.gls.repository.AgenceRepository;
import com.horeb.gls.repository.AgenceServicesRepository;
import com.horeb.gls.repository.ServicesRepository;
import com.horeb.gls.service.AgenceServicesService;

@Service
public class AgenceServicesServiceImpl implements AgenceServicesService {

    private final AgenceServicesRepository agenceServicesRepository;
    private final AgenceRepository agenceRepository;
    private final ServicesRepository servicesRepository;

    public AgenceServicesServiceImpl(AgenceServicesRepository agenceServicesRepository,
                                     AgenceRepository agenceRepository,
                                     ServicesRepository servicesRepository) {
        this.agenceServicesRepository = agenceServicesRepository;
        this.agenceRepository = agenceRepository;
        this.servicesRepository = servicesRepository;
    }

    @Override
    public AgenceServices saveAgenceServices(AgenceServicesDTO dto) {

        AgenceServices agenceServices = new AgenceServices();

        agenceServices.setAgenceServicesId(UUID.randomUUID().toString());
        agenceServices.setDateCreation(LocalDateTime.now());
        agenceServices.setDateModification(null);
        agenceServices.setDateActivation(dto.getDateActivation());
        agenceServices.setStatutAgenceServices(dto.isStatutAgenceServices());
        agenceServices.setCommentaires(dto.getCommentaires());
        agenceServices.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        // Load related entities
        Agence agence = agenceRepository.findById(dto.getAgenceId())
                .orElseThrow(() -> new RuntimeException("Agence not found with id: " + dto.getAgenceId()));

        Services services = servicesRepository.findById(dto.getServicesId())
                .orElseThrow(() -> new RuntimeException("Services not found with id: " + dto.getServicesId()));

        agenceServices.setAgence(agence);
        agenceServices.setServices(services);

        return agenceServicesRepository.save(agenceServices);
    }

    @Override
    public List<AgenceServices> getAllAgenceServices() {
        return agenceServicesRepository.findAll();
    }

    @Override
    public Optional<AgenceServices> getAgenceServicesById(String id) {
        return agenceServicesRepository.findById(id);
    }

    @Override
    public AgenceServices updateAgenceServices(String id, AgenceServicesDTO dto) {

        return agenceServicesRepository.findById(id)
                .map(existingAgenceServices -> {

                    existingAgenceServices.setDateActivation(dto.getDateActivation());
                    existingAgenceServices.setStatutAgenceServices(dto.isStatutAgenceServices());
                    existingAgenceServices.setCommentaires(dto.getCommentaires());
                    existingAgenceServices.setDateModification(LocalDateTime.now());
                    existingAgenceServices.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());

                    // Update related entities
                    Agence agence = agenceRepository.findById(dto.getAgenceId())
                            .orElseThrow(() -> new RuntimeException("Agence not found with id: " + dto.getAgenceId()));

                    Services services = servicesRepository.findById(dto.getServicesId())
                            .orElseThrow(() -> new RuntimeException("Services not found with id: " + dto.getServicesId()));

                    existingAgenceServices.setAgence(agence);
                    existingAgenceServices.setServices(services);

                    return agenceServicesRepository.save(existingAgenceServices);

                }).orElseThrow(() -> new RuntimeException("AgenceServices not found with id: " + id));
    }

    @Override
    public void deleteAgenceServices(String id) {

        if (!agenceServicesRepository.existsById(id)) {
            throw new RuntimeException("AgenceServices not found with id: " + id);
        }

        agenceServicesRepository.deleteById(id);
    }
}

