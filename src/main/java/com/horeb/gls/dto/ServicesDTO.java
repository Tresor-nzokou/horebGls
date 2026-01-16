package com.horeb.gls.dto;

public class ServicesDTO {

    private int codeService;
    private String nom;
    private String description;
    private Boolean statusService;
    private String category;
    private int fraisService;

    public ServicesDTO() {
    }

    public ServicesDTO(int codeService, String nom, String description,
                       Boolean statusService, String category, int fraisService) {
        this.codeService = codeService;
        this.nom = nom;
        this.description = description;
        this.statusService = statusService;
        this.category = category;
        this.fraisService = fraisService;
    }

    public int getCodeService() {
        return codeService;   // ✅ FIXED
    }

    public void setCodeService(int codeService) {
        this.codeService = codeService;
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

    public Boolean getStatusService() {
        return statusService;
    }

    public void setStatusService(Boolean statusService) {
        this.statusService = statusService;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getFraisService() {
        return fraisService;
    }

    public void setFraisService(int fraisService) {
        this.fraisService = fraisService;
    }

    @Override
    public String toString() {
        return "ServicesDTO{" +
                "codeService=" + codeService +
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                ", statusService=" + statusService +
                ", category='" + category + '\'' +
                ", fraisService=" + fraisService +
                '}';
    }
}
