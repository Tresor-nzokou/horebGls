package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.UserAgenceDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Agence;
import com.horeb.gls.model.User;
import com.horeb.gls.model.UserAgence;
import com.horeb.gls.repository.AgenceRepository;
import com.horeb.gls.repository.UserAgenceRepository;
import com.horeb.gls.repository.UserRepository;
import com.horeb.gls.service.UserAgenceService;

@Service
public class UserAgenceServiceImpl implements UserAgenceService {

    private final UserAgenceRepository userAgenceRepository;
    private final UserRepository userRepository;
    private final AgenceRepository agenceRepository;

    public UserAgenceServiceImpl(UserAgenceRepository userAgenceRepository,
                                 UserRepository userRepository,
                                 AgenceRepository agenceRepository) {
        this.userAgenceRepository = userAgenceRepository;
        this.userRepository = userRepository;
        this.agenceRepository = agenceRepository;
    }

    @Override
    public UserAgence saveUserAgence(UserAgenceDTO dto) {

        // Validation minimale
        if (dto.getUserId() == null || dto.getAgenceId() == null) {
            throw new RuntimeException("userId and agenceId are required");
        }

        UserAgence userAgence = new UserAgence();

        userAgence.setUserAgenceId(UUID.randomUUID().toString());
        userAgence.setDateCreation(LocalDateTime.now());
        userAgence.setDateModification(null);
        userAgence.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        // Load related entities
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + dto.getUserId()));

        Agence agence = agenceRepository.findById(dto.getAgenceId())
                .orElseThrow(() ->
                        new RuntimeException("Agence not found with id: " + dto.getAgenceId()));

        userAgence.setUser(user);
        userAgence.setAgence(agence);

        return userAgenceRepository.save(userAgence);
    }

    @Override
    public List<UserAgence> getAllUserAgences() {
        return userAgenceRepository.findAll();
    }

    @Override
    public Optional<UserAgence> getUserAgenceById(String id) {
        return userAgenceRepository.findById(id);
    }

    @Override
    public UserAgence updateUserAgence(String id, UserAgenceDTO dto) {

        return userAgenceRepository.findById(id)
                .map(existingUserAgence -> {

                    if (dto.getUserId() == null || dto.getAgenceId() == null) {
                        throw new RuntimeException("userId and agenceId are required");
                    }

                    existingUserAgence.setDateModification(LocalDateTime.now());
                    existingUserAgence.setStatusBd(
                            EnumProject.Business_Status_StateDb_Update.toString());

                    // Update related entities
                    User user = userRepository.findById(dto.getUserId())
                            .orElseThrow(() ->
                                    new RuntimeException("User not found with id: " + dto.getUserId()));

                    Agence agence = agenceRepository.findById(dto.getAgenceId())
                            .orElseThrow(() ->
                                    new RuntimeException("Agence not found with id: " + dto.getAgenceId()));

                    existingUserAgence.setUser(user);
                    existingUserAgence.setAgence(agence);

                    return userAgenceRepository.save(existingUserAgence);

                }).orElseThrow(() ->
                        new RuntimeException("UserAgence not found with id: " + id));
    }

    @Override
    public void deleteUserAgence(String id) {

        if (!userAgenceRepository.existsById(id)) {
            throw new RuntimeException("UserAgence not found with id: " + id);
        }

        userAgenceRepository.deleteById(id);
    }
}
