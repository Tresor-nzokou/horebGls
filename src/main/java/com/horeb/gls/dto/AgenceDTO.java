package com.horeb.gls.dto;

import java.time.LocalTime;

public class AgenceDTO {
    private String nom;
    private String agenceCode;
    private String adresse;
    private String etat;
    private int telephone;
    private LocalTime heureOverture;
    private LocalTime heureFermeture;
    public AgenceDTO() {

    }
    public AgenceDTO(String nom, String agenceCode, String adresse, String etat, int telephone,
                     LocalTime heureOverture, LocalTime heureFermeture) {
        this.nom = nom;
        this.agenceCode = agenceCode;
        this.adresse = adresse;
        this.etat = etat;
        this.telephone = telephone;
        this.heureOverture = heureOverture;
        this.heureFermeture = heureFermeture;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAgenceCode() {
        return agenceCode;
    }

    public void setAgenceCode(String agenceCode) {
        this.agenceCode = agenceCode;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public int getTelephone() {
        return telephone;
    }

    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }

    public LocalTime getHeureOverture() {
        return heureOverture;
    }

    public void setHeureOverture(LocalTime heureOverture) {
        this.heureOverture = heureOverture;
    }

    public LocalTime getHeureFermeture() {
        return heureFermeture;
    }

    public void setHeureFermeture(LocalTime heureFermeture) {
        this.heureFermeture = heureFermeture;
    }
    @Override
    public String toString() {
        return "AgenceDTO{" +
                "nom='" + nom + '\'' +
                ", agenceCode='" + agenceCode + '\'' +
                ", adresse='" + adresse + '\'' +
                ", etat='" + etat + '\'' +
                ", telephone=" + telephone +
                ", heureOverture=" + heureOverture +
                ", heureFermeture=" + heureFermeture +
                '}';
    }
}
