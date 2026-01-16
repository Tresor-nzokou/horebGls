package com.horeb.gls.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class TicketDTO {

    private String nom;
    private String numeroTicket; 
    private LocalDateTime dateEmission;
    private Boolean status;
    private String priorite;
    private LocalTime tempsAttenteEstime;

    private String clientId;
    private String agenceServicesId;

    public TicketDTO() {}

    public TicketDTO(String nom, String numeroTicket, LocalDateTime dateEmission,
                     Boolean status, String priorite, LocalTime tempsAttenteEstime,
                     String clientId, String agenceServicesId) {

        this.nom = nom;
        this.numeroTicket = numeroTicket;
        this.dateEmission = dateEmission;
        this.status = status;
        this.priorite = priorite;
        this.tempsAttenteEstime = tempsAttenteEstime;
        this.clientId = clientId;
        this.agenceServicesId = agenceServicesId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNumeroTicket() {
        return numeroTicket;
    }

    public void setNumeroTicket(String numeroTicket) {
        this.numeroTicket = numeroTicket;
    }

    public LocalDateTime getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(LocalDateTime dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public LocalTime getTempsAttenteEstime() {
        return tempsAttenteEstime;
    }

    public void setTempsAttenteEstime(LocalTime tempsAttenteEstime) {
        this.tempsAttenteEstime = tempsAttenteEstime;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getAgenceServicesId() {
        return agenceServicesId;
    }

    public void setAgenceServicesId(String agenceServicesId) {
        this.agenceServicesId = agenceServicesId;
    }

    @Override
    public String toString() {
        return "TicketDTO{" +
                "nom='" + nom + '\'' +
                ", numeroTicket='" + numeroTicket + '\'' +
                ", dateEmission=" + dateEmission +
                ", status=" + status +
                ", priorite='" + priorite + '\'' +
                ", tempsAttenteEstime=" + tempsAttenteEstime +
                ", clientId='" + clientId + '\'' +
                ", agenceServicesId='" + agenceServicesId + '\'' +
                '}';
    }
}
