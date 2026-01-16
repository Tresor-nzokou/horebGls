package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.EntrepriseDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Client;
import com.horeb.gls.model.Entreprise;
import com.horeb.gls.repository.ClientRepository;
import com.horeb.gls.repository.EntrepriseRepository;
import com.horeb.gls.service.EntrepriseService;

@Service
public class EntrepriseServiceImpl implements EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;
    private final ClientRepository clientRepository;  // ✅ NEW

    public EntrepriseServiceImpl(EntrepriseRepository entrepriseRepository,
                                 ClientRepository clientRepository) {
        this.entrepriseRepository = entrepriseRepository;
        this.clientRepository = clientRepository;  // ✅
    }

    @Override
    public Entreprise saveEntreprise(EntrepriseDTO dto) {

        Entreprise entreprise = new Entreprise();

        entreprise.setEntrepriseId(UUID.randomUUID().toString());
        entreprise.setDateCreation(LocalDateTime.now());
        entreprise.setDateModification(null);
        entreprise.setNom(dto.getNom());
        entreprise.setRccm(dto.getRccm());
        entreprise.setNiu(dto.getNiu());
        entreprise.setEmail(dto.getEmail());
        entreprise.setTelephone(dto.getTelephone());
        entreprise.setLieu(dto.getLieu());
        entreprise.setRue(dto.getRue());
        entreprise.setBoitePostal(dto.getBoitePostal());
        entreprise.setDateCreationEntreprise(dto.getDateCreationEntreprise());
        entreprise.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        Client responsable = clientRepository.findById(dto.getResponsableId())
                .orElseThrow(() -> new RuntimeException(
                        "Client (Responsable) not found with id: " + dto.getResponsableId()
                ));

        entreprise.setResponsable(responsable); // ✅ Set foreign key

        return entrepriseRepository.save(entreprise);
    }

    @Override
    public List<Entreprise> getAllEntreprise() {
        return entrepriseRepository.findAll();
    }

    @Override
    public Optional<Entreprise> getEntrepriseById(String id) {
        return entrepriseRepository.findById(id);
    }

    @Override
    public Entreprise updateEntreprise(String id, EntrepriseDTO dto) {
        return entrepriseRepository.findById(id)
                .map(existingEntreprise -> {

                    existingEntreprise.setNom(dto.getNom());
                    existingEntreprise.setRccm(dto.getRccm());
                    existingEntreprise.setNiu(dto.getNiu());
                    existingEntreprise.setEmail(dto.getEmail());
                    existingEntreprise.setTelephone(dto.getTelephone());
                    existingEntreprise.setLieu(dto.getLieu());
                    existingEntreprise.setRue(dto.getRue());
                    existingEntreprise.setBoitePostal(dto.getBoitePostal());
                    existingEntreprise.setDateCreationEntreprise(dto.getDateCreationEntreprise());
                    existingEntreprise.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());
                    existingEntreprise.setDateModification(LocalDateTime.now());

                    // ✅ Update responsable
                    Client responsable = clientRepository.findById(dto.getResponsableId())
                            .orElseThrow(() -> new RuntimeException(
                                    "Client (Responsable) not found with id: " + dto.getResponsableId()
                            ));

                    existingEntreprise.setResponsable(responsable);

                    return entrepriseRepository.save(existingEntreprise);
                })
                .orElseThrow(() -> new RuntimeException("Entreprise non trouvée avec id: " + id));
    }

    @Override
    public void deleteEntreprise(String id) {
        if (!entrepriseRepository.existsById(id)) {
            throw new RuntimeException("Entreprise non trouvée avec id: " + id);
        }
        entrepriseRepository.deleteById(id);
    }
}
