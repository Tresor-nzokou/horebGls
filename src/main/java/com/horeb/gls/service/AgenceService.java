package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.AgenceDTO;
import com.horeb.gls.model.Agence;


public interface AgenceService {
    Agence saveAgence(AgenceDTO agence);
    List<Agence> getAllAgence();
    Optional<Agence> getAgenceById(String id);
    Agence updateAgence(String id, AgenceDTO agence);
    void deleteAgence(String id);
}

