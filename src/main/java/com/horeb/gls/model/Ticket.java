package com.horeb.gls.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "Ticket")
public class Ticket {

    private String ticketId;
    private String nom;
    private String numeroTicket; // 
    private LocalDateTime dateEmission;
    private Boolean status;
    private String priorite;
    private LocalTime tempsAttenteEstime;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    // CLIENT ATTRIBUTE (FROM Client CLASS)
    private Client client;

    // AGENCE SERVICES ATTRIBUTE
    private AgenceServices agenceServices;

    public Ticket() {}

    public Ticket(String ticketId, String nom, String numeroTicket,
                  LocalDateTime dateEmission, Boolean status, String priorite,
                  LocalTime tempsAttenteEstime, LocalDateTime dateCreation,
                  LocalDateTime dateModification, String statusBd,
                  Client client, AgenceServices agenceServices) {

        this.ticketId = ticketId;
        this.nom = nom;
        this.numeroTicket = numeroTicket;
        this.dateEmission = dateEmission;
        this.status = status;
        this.priorite = priorite;
        this.tempsAttenteEstime = tempsAttenteEstime;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
        this.statusBd = statusBd;
        this.client = client;
        this.agenceServices = agenceServices;
    }

    // ===================== ID =====================
    @Id
    @Column(name = "ticket_id", nullable = false)
    public String getTicketId() {
        return ticketId;
    }

    // ===================== BASIC FIELDS =====================
    @Column(name = "nom")
    public String getNom() {
        return nom;
    }

    @Column(name = "numero_ticket", length = 50)
    public String getNumeroTicket() {
        return numeroTicket;
    }

    @Column(name = "date_emission")
    public LocalDateTime getDateEmission() {
        return dateEmission;
    }

    @Column(name = "status")
    public Boolean getStatus() {
        return status;
    }

    @Column(name = "priorite")
    public String getPriorite() {
        return priorite;
    }

    @Column(name = "temps_attente_estime")
    public LocalTime getTempsAttenteEstime() {
        return tempsAttenteEstime;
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

    // ===================== RELATIONS =====================

    // CLIENT RELATION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", referencedColumnName = "client_id")
    public Client getClient() {
        return client;
    }

    // AGENCE SERVICES RELATION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agence_services_id", referencedColumnName = "agence_services_id")
    public AgenceServices getAgenceServices() {
        return agenceServices;
    }

    // ===================== SETTERS =====================
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setNumeroTicket(String numeroTicket) {
        this.numeroTicket = numeroTicket;
    }

    public void setDateEmission(LocalDateTime dateEmission) {
        this.dateEmission = dateEmission;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public void setTempsAttenteEstime(LocalTime tempsAttenteEstime) {
        this.tempsAttenteEstime = tempsAttenteEstime;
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

    public void setClient(Client client) {
        this.client = client;
    }

    public void setAgenceServices(AgenceServices agenceServices) {
        this.agenceServices = agenceServices;
    }
}
