package com.horeb.gls.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "UserAgence")
public class UserAgence {

    private String userAgenceId;
    private User user;
    private Agence agence;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    public UserAgence() {}

    public UserAgence(String userAgenceId, User user, Agence agence,
                      LocalDateTime dateCreation, LocalDateTime dateModification,
                      String statusBd) {
        this.userAgenceId = userAgenceId;
        this.user = user;
        this.agence = agence;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
        this.statusBd = statusBd;
    }

    @Id
    @Column(name = "user_agence_id", nullable = false)
    public String getUserAgenceId() {
        return userAgenceId;
    }

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    public User getUser() {
        return user;
    }

    @ManyToOne
    @JoinColumn(name = "agence_id", referencedColumnName = "agence_id")
    public Agence getAgence() {
        return agence;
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

    public void setUserAgenceId(String userAgenceId) {
        this.userAgenceId = userAgenceId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setAgence(Agence agence) {
        this.agence = agence;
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
