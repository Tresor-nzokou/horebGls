package com.horeb.gls.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "AgenceServices")
public class AgenceServices {

    private String agenceServicesId;
    private Agence agence;
    private Services services;
    private LocalDate dateActivation;
    private boolean statutAgenceServices;
    private String commentaires;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    public AgenceServices() {}

    public AgenceServices(String agenceServicesId, Agence agence, Services services,
                          LocalDate dateActivation, boolean statutAgenceServices,
                          String commentaires, LocalDateTime dateCreation,
                          LocalDateTime dateModification, String statusBd) {
        this.agenceServicesId = agenceServicesId;
        this.agence = agence;
        this.services = services;
        this.dateActivation = dateActivation;
        this.statutAgenceServices = statutAgenceServices;
        this.commentaires = commentaires;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
        this.statusBd = statusBd;
    }

    @Id
    @Column(name = "agence_services_id", nullable = false)
    public String getAgenceServicesId() {
        return agenceServicesId;
    }

    @ManyToOne
    @JoinColumn(name = "agence_id", referencedColumnName = "agence_id")
    public Agence getAgence() {
        return agence;
    }

    @ManyToOne
    @JoinColumn(name = "service_id", referencedColumnName = "service_id")
    public Services getServices() {
        return services;
    }

    @Column(name = "date_activation")
    public LocalDate getDateActivation() {
        return dateActivation;
    }

    @Column(name = "statut_agence_services")
    public boolean isStatutAgenceServices() {
        return statutAgenceServices;
    }

    @Column(name = "commentaires", length = 255)
    public String getCommentaires() {
        return commentaires;
    }

    @Column(name = "date_creation")
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    @Column(name = "date_modification")
    public LocalDateTime getDateModification() {
        return dateModification;
    }

    @Column(name = "status_bd", length = 64)
    public String getStatusBd() {
        return statusBd;
    }

    public void setAgenceServicesId(String agenceServicesId) {
        this.agenceServicesId = agenceServicesId;
    }

    public void setAgence(Agence agence) {
        this.agence = agence;
    }

    public void setServices(Services services) {
        this.services = services;
    }

    public void setDateActivation(LocalDate dateActivation) {
        this.dateActivation = dateActivation;
    }

    public void setStatutAgenceServices(boolean statutAgenceServices) {
        this.statutAgenceServices = statutAgenceServices;
    }

    public void setCommentaires(String commentaires) {
        this.commentaires = commentaires;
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
