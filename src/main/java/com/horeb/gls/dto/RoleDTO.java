package com.horeb.gls.dto;

public class RoleDTO {

    private String nom;
    private String description;

    public RoleDTO() {
    }

    public RoleDTO(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "RoleDTO{" +
                "nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

