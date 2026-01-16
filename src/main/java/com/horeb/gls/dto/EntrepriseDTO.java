package com.horeb.gls.dto;

import java.time.LocalDate;

public class EntrepriseDTO {

    private String nom;
    private String rccm;
    private String niu;
    private String email;
    private int telephone;
    private String lieu;
    private String rue;
    private String boitePostal;
    private LocalDate dateCreationEntreprise;
    private String responsableId;

    public EntrepriseDTO() {
    }

    public EntrepriseDTO(String nom, String rccm, String niu, String email,
                         int telephone, String lieu, String rue,
                         String boitePostal, LocalDate dateCreationEntreprise,
                         String responsableId) {

        this.nom = nom;
        this.rccm = rccm;
        this.niu = niu;
        this.email = email;
        this.telephone = telephone;
        this.lieu = lieu;
        this.rue = rue;
        this.boitePostal = boitePostal;
        this.dateCreationEntreprise = dateCreationEntreprise;
        this.responsableId = responsableId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getRccm() {
        return rccm;
    }

    public void setRccm(String rccm) {
        this.rccm = rccm;
    }

    public String getNiu() {
        return niu;
    }

    public void setNiu(String niu) {
        this.niu = niu;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getTelephone() {
        return telephone;
    }

    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public String getRue() {
        return rue;
    }

    public void setRue(String rue) {
        this.rue = rue;
    }

    public String getBoitePostal() {
        return boitePostal;
    }

    public void setBoitePostal(String boitePostal) {
        this.boitePostal = boitePostal;
    }

    public LocalDate getDateCreationEntreprise() {
        return dateCreationEntreprise;
    }

    public void setDateCreationEntreprise(LocalDate dateCreationEntreprise) {
        this.dateCreationEntreprise = dateCreationEntreprise;
    }

    // ✅ NEW GETTER/SETTER
    public String getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(String responsableId) {
        this.responsableId = responsableId;
    }

    @Override
    public String toString() {
        return "EntrepriseDTO{" +
                "nom='" + nom + '\'' +
                ", rccm='" + rccm + '\'' +
                ", niu='" + niu + '\'' +
                ", email='" + email + '\'' +
                ", telephone=" + telephone +
                ", lieu='" + lieu + '\'' +
                ", rue='" + rue + '\'' +
                ", boitePostal='" + boitePostal + '\'' +
                ", dateCreationEntreprise=" + dateCreationEntreprise +
                ", responsableId='" + responsableId + '\'' +
                '}';
    }
}
