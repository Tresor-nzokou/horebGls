package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.AgenceDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Agence;
import com.horeb.gls.repository.AgenceRepository;
import com.horeb.gls.service.AgenceService;
@Service
public class AgenceServiceImpl implements AgenceService {

    private final AgenceRepository agenceRepository;

    public AgenceServiceImpl(AgenceRepository agenceRepository) {
        this.agenceRepository = agenceRepository;
    }

    @Override
    public Agence saveAgence(AgenceDTO dto) {
        Agence agence = new Agence();
        agence.setAgenceId(UUID.randomUUID().toString());
        agence.setDateCreation(LocalDateTime.now());
        agence.setDateModification(null);
        agence.setNom(dto.getNom());
        agence.setAgenceCode(dto.getAgenceCode());
        agence.setAdresse(dto.getAdresse());
        agence.setEtat(dto.getEtat());
        agence.setTelephone(dto.getTelephone());
        agence.setHeureOverture(dto.getHeureOverture());
        agence.setHeureFermeture(dto.getHeureFermeture());
        agence.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> getAllAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public Optional<Agence> getAgenceById(String id) {
        return agenceRepository.findById(id);
    }

    @Override
    public Agence updateAgence(String id, AgenceDTO agence) {
        return agenceRepository.findById(id)
                .map(existingAgence -> {
                    existingAgence.setNom(agence.getNom());
                    existingAgence.setTelephone(agence.getTelephone());
                    existingAgence.setAgenceCode(agence.getAgenceCode());
                    existingAgence.setAdresse(agence.getAdresse());
                    existingAgence.setEtat(agence.getEtat());
                    existingAgence.setHeureOverture(agence.getHeureOverture());
                    existingAgence.setHeureFermeture(agence.getHeureFermeture());
                    existingAgence.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());
                    existingAgence.setDateModification(LocalDateTime.now());
                    return agenceRepository.save(existingAgence);
                })
                .orElseThrow(() -> new RuntimeException("Agence non trouvé avec id: " + id));
    }

    @Override
    public void deleteAgence(String id) {
        if (!agenceRepository.existsById(id)) {
            throw new RuntimeException("Agence non trouvé avec id: " + id);
        }
        agenceRepository.deleteById(id);
    }
}
