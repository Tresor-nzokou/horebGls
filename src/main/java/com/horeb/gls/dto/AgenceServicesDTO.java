package com.horeb.gls.dto;

import java.time.LocalDate;

public class AgenceServicesDTO {

    private String agenceId;
    private String servicesId;
    private LocalDate dateActivation;
    private boolean statutAgenceServices;
    private String commentaires;

    public AgenceServicesDTO() {
    }

    public AgenceServicesDTO(String agenceId, String servicesId,
                             LocalDate dateActivation, boolean statutAgenceServices,
                             String commentaires) {
        this.agenceId = agenceId;
        this.servicesId = servicesId;
        this.dateActivation = dateActivation;
        this.statutAgenceServices = statutAgenceServices;
        this.commentaires = commentaires;
    }

    public String getAgenceId() {
        return agenceId;
    }

    public void setAgenceId(String agenceId) {
        this.agenceId = agenceId;
    }

    public String getServicesId() {
        return servicesId;
    }

    public void setServicesId(String servicesId) {
        this.servicesId = servicesId;
    }

    public LocalDate getDateActivation() {
        return dateActivation;
    }

    public void setDateActivation(LocalDate dateActivation) {
        this.dateActivation = dateActivation;
    }

    public boolean isStatutAgenceServices() {
        return statutAgenceServices;
    }

    public void setStatutAgenceServices(boolean statutAgenceServices) {
        this.statutAgenceServices = statutAgenceServices;
    }

    public String getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(String commentaires) {
        this.commentaires = commentaires;
    }

    @Override
    public String toString() {
        return "AgenceServicesDTO{" +
                "agenceId='" + agenceId + '\'' +
                ", servicesId='" + servicesId + '\'' +
                ", dateActivation=" + dateActivation +
                ", statutAgenceServices=" + statutAgenceServices +
                ", commentaires='" + commentaires + '\'' +
                '}';
    }
}

