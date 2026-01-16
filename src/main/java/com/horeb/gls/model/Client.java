package com.horeb.gls.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
@Table(name="client")
public class Client {


    private String clientId;
    private String nom;
    private String email;
    private String numeroIdentite;
    private int telephone;
    private LocalDate dateInscription;
    private boolean statutClient;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";



    public Client(){
    	super();
    }
    public Client(String clientId, String nom,String email, String numeroIdentite, int telephone, LocalDate dateInscription, boolean statutClient,
                 LocalDateTime dateCreation, LocalDateTime dateModification, String statusBd){
        super();
        this.nom=nom;
        this.email=email;
        this.numeroIdentite=numeroIdentite;
        this.telephone=telephone;
        this.dateInscription=dateInscription;
        this.statutClient=statutClient;
        this.dateCreation=dateCreation;
        this.dateModification=dateModification;
        this.statusBd=statusBd;

    }
    @Id
    @Column(name = "client_id")
    public String getClientId() {
        return clientId;
    }
    @Column(name = "nom")
    public String getNom() {
        return nom;
    }
    @Column(name = "email")
    public String getEmail() {
        return email;
    }
    @Column(name = "numeroIdentite")
    public String getNumeroIdentite() {
        return numeroIdentite;
    }
    @Column(name = "telephone")
    public int getTelephone() {
        return telephone;
    }
    @Column(name = "dateInscription")
    public LocalDate getDateInscription() {
        return dateInscription;
    }
    @Column(name = "statutClient")
    public boolean getStatutClient() {
        return statutClient;
    }
    @Column(name = "dateCreation")
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    @Column(name = "dateModification")
    public LocalDateTime getDateModification() {
        return dateModification;
    }
    @Column(name = "statusBd")
    public String getStatusBd () {
        return statusBd;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setNumeroIdentite(String  numeroIdentite) {
        this.numeroIdentite = numeroIdentite;
    }
    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }
    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }
    public void setStatutClient(Boolean statutClient) {
        this.statutClient = statutClient;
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