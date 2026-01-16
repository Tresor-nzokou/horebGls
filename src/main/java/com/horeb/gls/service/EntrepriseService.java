package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.EntrepriseDTO;
import com.horeb.gls.model.Entreprise;

public interface EntrepriseService {

    Entreprise saveEntreprise(EntrepriseDTO entreprise); // FIXED
    List<Entreprise> getAllEntreprise();
    Optional<Entreprise> getEntrepriseById(String id);
    Entreprise updateEntreprise(String id, EntrepriseDTO entreprise);
    void deleteEntreprise(String id);
}