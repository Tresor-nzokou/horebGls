package com.horeb.gls.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name="Agence")
public class Agence {
    private String agenceId;
    private String nom;
    private String agenceCode;
    private String adresse;
    private String etat;
    private int telephone;
    private LocalTime heureOverture;
    private LocalTime heureFermeture;
    private LocalDateTime dateCreation ;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";


    public Agence() {
        super();
    }
    public Agence(String agenceId, String nom, String agenceCode, String adresse,String etat, int telephone,
                  LocalTime heureOverture, LocalTime heureFermeture, LocalDateTime dateCreation, LocalDateTime dateModification, String statusBd){

    this.nom=nom;
    this.agenceCode=agenceCode;
    this.adresse=adresse;
    this.etat=etat;
    this.telephone=telephone;
    this.heureOverture=heureOverture;
    this.heureFermeture=heureFermeture;
    this.dateCreation=dateCreation;
    this.dateModification=dateModification;
    this.statusBd=statusBd;
    }

    @Id
    @Column(name = "agence_id")
    public String getAgenceId() {
        return agenceId;
    }
    @Column(name = "nom")
    public String getNom() {
        return nom;
    }
    @Column(name = "code_agence")
    public String getAgenceCode() {
        return agenceCode;
    }
    @Column(name = "adresse")
    public String getAdresse() {
        return adresse;
    }
    @Column(name = "etat")
    public String getEtat() {
        return etat;
    }
    @Column(name = "telephone")
    public int getTelephone() {
        return telephone;
    }
    @Column(name = "heur_overture")
    public LocalTime getHeureOverture() {
        return heureOverture;
    }
    @Column(name = "heur_Fermeture")
    public LocalTime getHeureFermeture() {
        return heureFermeture;
    }
    @Column(name = "Date_Creation")
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    @Column(name = "Date_Modification")
    public LocalDateTime getDateModification() {
        return dateModification;
    }
    @Column(name = "statutBd")
    public String getStatusBd() {
        return statusBd;
    }

    public void setAgenceId(String agenceId) {
        this.agenceId = agenceId;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setAgenceCode(String agenceCode) {
        this.agenceCode = agenceCode;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public void setEtat(String etat) {
        this.etat = etat;
    }
    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }
    public void setHeureOverture(LocalTime heureOverture) {
        this.heureOverture = heureOverture;
    }
    public void setHeureFermeture(LocalTime heureFermeture) {
        this.heureFermeture = heureFermeture;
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
