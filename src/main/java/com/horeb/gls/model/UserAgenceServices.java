package com.horeb.gls.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "UserAgenceServices")
public class UserAgenceServices {

    private String userAgenceServicesId;
    private User user;
    private AgenceServices agenceServices;

    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    public UserAgenceServices() {}

    public UserAgenceServices(String userAgenceServicesId, User user,
                              AgenceServices agenceServices,
                              LocalDateTime dateCreation,
                              LocalDateTime dateModification,
                              String statusBd) {
        this.userAgenceServicesId = userAgenceServicesId;
        this.user = user;
        this.agenceServices = agenceServices;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
        this.statusBd = statusBd;
    }

    @Id
    @Column(name = "user_agence_services_id", nullable = false)
    public String getUserAgenceServicesId() {
        return userAgenceServicesId;
    }

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    public User getUser() {
        return user;
    }

    @ManyToOne
    @JoinColumn(name = "agence_services_id", referencedColumnName = "agence_services_id")
    public AgenceServices getAgenceServices() {
        return agenceServices;
    }

    @Column(name = "date_creation")
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    @Column(name = "date_modification")
    public LocalDateTime getDateModification() {
        return dateModification;
    }

    @Column(name = "status_bd")
    public String getStatusBd() {
        return statusBd;
    }

    public void setUserAgenceServicesId(String userAgenceServicesId) {
        this.userAgenceServicesId = userAgenceServicesId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setAgenceServices(AgenceServices agenceServices) {
        this.agenceServices = agenceServices;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    public void setStatusBd(String statusBd) {
        this.statusBd = statusBd;
    }
}
