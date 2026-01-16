package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.UserAgenceServicesDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.AgenceServices;
import com.horeb.gls.model.User;
import com.horeb.gls.model.UserAgenceServices;
import com.horeb.gls.repository.AgenceServicesRepository;
import com.horeb.gls.repository.UserAgenceServicesRepository;
import com.horeb.gls.repository.UserRepository;
import com.horeb.gls.service.UserAgenceServicesService;

@Service
public class UserAgenceServicesServiceImpl implements UserAgenceServicesService {

    private final UserAgenceServicesRepository userAgenceServicesRepository;
    private final UserRepository userRepository;
    private final AgenceServicesRepository agenceServicesRepository;

    public UserAgenceServicesServiceImpl(
            UserAgenceServicesRepository userAgenceServicesRepository,
            UserRepository userRepository,
            AgenceServicesRepository agenceServicesRepository) {

        this.userAgenceServicesRepository = userAgenceServicesRepository;
        this.userRepository = userRepository;
        this.agenceServicesRepository = agenceServicesRepository;
    }

    @Override
    public UserAgenceServices saveUserAgenceServices(UserAgenceServicesDTO dto) {

        UserAgenceServices userAgenceServices = new UserAgenceServices();

        userAgenceServices.setUserAgenceServicesId(UUID.randomUUID().toString());
        userAgenceServices.setDateCreation(LocalDateTime.now());
        userAgenceServices.setDateModification(null);
        userAgenceServices.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException(
                        "User not found with id: " + dto.getUserId()));

        AgenceServices agenceServices = agenceServicesRepository.findById(dto.getAgenceServicesId())
                .orElseThrow(() -> new RuntimeException(
                        "AgenceServices not found with id: " + dto.getAgenceServicesId()));

        userAgenceServices.setUser(user);
        userAgenceServices.setAgenceServices(agenceServices);

        return userAgenceServicesRepository.save(userAgenceServices);
    }

    @Override
    public List<UserAgenceServices> getAllUserAgenceServices() {
        return userAgenceServicesRepository.findAll();
    }

    @Override
    public Optional<UserAgenceServices> getUserAgenceServicesById(String id) {
        return userAgenceServicesRepository.findById(id);
    }

    @Override
    public UserAgenceServices updateUserAgenceServices(String id, UserAgenceServicesDTO dto) {

        return userAgenceServicesRepository.findById(id)
                .map(existing -> {

                    User user = userRepository.findById(dto.getUserId())
                            .orElseThrow(() -> new RuntimeException(
                                    "User not found with id: " + dto.getUserId()));

                    AgenceServices agenceServices = agenceServicesRepository.findById(dto.getAgenceServicesId())
                            .orElseThrow(() -> new RuntimeException(
                                    "AgenceServices not found with id: " + dto.getAgenceServicesId()));

                    existing.setUser(user);
                    existing.setAgenceServices(agenceServices);
                    existing.setDateModification(LocalDateTime.now());
                    existing.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());

                    return userAgenceServicesRepository.save(existing);

                }).orElseThrow(() ->
                        new RuntimeException("UserAgenceServices not found with id: " + id));
    }

    @Override
    public void deleteUserAgenceServices(String id) {

        if (!userAgenceServicesRepository.existsById(id)) {
            throw new RuntimeException("UserAgenceServices not found with id: " + id);
        }

        userAgenceServicesRepository.deleteById(id);
    }
}
