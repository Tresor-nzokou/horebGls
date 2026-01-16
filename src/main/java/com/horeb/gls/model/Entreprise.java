package com.horeb.gls.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Entreprise")
public class Entreprise {

    @Id
    @Column(name = "Entreprise_id", nullable = false)
    private String entrepriseId;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "rccm")
    private String rccm;

    @Column(name = "niu")
    private String niu;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "telephone")
    private int telephone;

    @Column(name = "lieu")
    private String lieu;

    @Column(name = "rue")
    private String rue;

    @Column(name = "boitePostal")
    private String boitePostal;

    @Column(name = "status")
    private Boolean status = true;

    @Column(name = "date_creation_entreprise")
    private LocalDate dateCreationEntreprise;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    @Column(name = "date_modification")
    private LocalDateTime dateModification;

    @Column(name = "status_bd", length = 64)
    private String statusBd = "Business_Status_StateDb_Create";

    // ✅ Responsable from Client table
    @ManyToOne
    @JoinColumn(name = "responsable_id", referencedColumnName = "client_id")
    private Client responsable;

    // ======== Constructors ========

    public Entreprise() {
        super();
    }

    public Entreprise(String entrepriseId, String nom, String rccm, String niu, String email,
                      int telephone, String lieu, String rue, String boitePostal,
                      Boolean status, LocalDateTime dateModification, LocalDateTime dateCreation,
                      LocalDate dateCreationEntreprise, String statusBd, Client responsable) {

        this.entrepriseId = entrepriseId;
        this.nom = nom;
        this.rccm = rccm;
        this.niu = niu;
        this.email = email;
        this.telephone = telephone;
        this.lieu = lieu;
        this.rue = rue;
        this.boitePostal = boitePostal;
        this.status = status;
        this.dateModification = dateModification;
        this.dateCreation = dateCreation;
        this.dateCreationEntreprise = dateCreationEntreprise;
        this.statusBd = statusBd;
        this.responsable = responsable;
    }

    // ======== Getters ========

    public String getEntrepriseId() {
        return entrepriseId;
    }

    public String getNom() {
        return nom;
    }

    public String getRccm() {
        return rccm;
    }

    public String getNiu() {
        return niu;
    }

    public String getEmail() {
        return email;
    }

    public int getTelephone() {
        return telephone;
    }

    public String getLieu() {
        return lieu;
    }

    public String getRue() {
        return rue;
    }

    public String getBoitePostal() {
        return boitePostal;
    }

    public Boolean getStatus() {
        return status;
    }

    public LocalDate getDateCreationEntreprise() {
        return dateCreationEntreprise;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public String getStatusBd() {
        return statusBd;
    }

    public Client getResponsable() {
        return responsable;
    }

    // ======== Setters ========

    public void setEntrepriseId(String entrepriseId) {
        this.entrepriseId = entrepriseId;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setRccm(String rccm) {
        this.rccm = rccm;
    }

    public void setNiu(String niu) {
        this.niu = niu;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public void setRue(String rue) {
        this.rue = rue;
    }

    public void setBoitePostal(String boitePostal) {
        this.boitePostal = boitePostal;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public void setDateCreationEntreprise(LocalDate dateCreationEntreprise) {
        this.dateCreationEntreprise = dateCreationEntreprise;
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

    public void setResponsable(Client responsable) {
        this.responsable = responsable;
    }

   
}
