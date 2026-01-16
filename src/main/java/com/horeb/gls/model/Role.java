package com.horeb.gls.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="role")
public class Role {
    private String roleId;
    private String nom;
    private String description;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    

    public Role() {
		super();
	}
	public Role(String roleId, String nom, String description, LocalDateTime dateCreation, LocalDateTime dateModification,
                String statusBd) {
        super();
        this.roleId = roleId;
        this.nom = nom;
        this.description = description;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
        this.statusBd = statusBd;
    }
    @Id
    @Column(name = "role_id")
    public String getRoleId() {
        return roleId;
    }

    @Column(name = "nom")
    public String getNom() {
        return nom;
    }

    @Column(name = "description")
    public String getDescription() {
        return description;
    }

    // -------------------------------
    // Setters
    // -------------------------------

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Column(name = "date_creation")
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    @Column(name = "date_modification")
    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    @Column(name = "status_bd", length = 64)
    public String getStatusBd() {
        return statusBd;
    }

    public void setStatusBd(String statusBd) {
        this.statusBd = statusBd;
    }
}
