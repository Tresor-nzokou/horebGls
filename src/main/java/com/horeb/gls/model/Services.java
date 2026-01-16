package com.horeb.gls.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name="Services")
public class Services {

    private String serviceId;
    private int CodeService;
    private String nom;
    private String description;
    private Boolean StatusService;
    private String category;
    private int FraisService;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    public Services() {}

    public Services(String serviceId, int CodeService, String nom, String description, Boolean StatusService,String category,int FraisService, LocalDateTime dateCreation,
                   LocalDateTime dateModification, String statusBd) {
        this.CodeService=CodeService;
        this.nom=nom;
        this.description=description;
        this.StatusService=StatusService;
        this.category=category;
        this.FraisService=FraisService;
        this.dateCreation=dateCreation;
        this.dateModification=dateModification;
        this.statusBd=statusBd;
    }
    @Id
    @Column(name = "Service_id")
    public String getServiceId() {
        return serviceId;

    }
    @Column(name= "nom")
    public String getNom(){
        return nom;
    }

    @Column(name= "CodeService")
    public int getCodeService(){
        return CodeService;
    }
    @Column(name= "description")
    public String getDescription(){
        return description;
    }
    @Column(name= "StatusService")
    public Boolean getStatusService(){
        return StatusService;
    }
    @Column(name= "category")
    public String getCategory(){
        return category;
    }
    @Column(name= "FraisService")
    public int getFraisService(){
        return FraisService;
    }

@Column(name = "dateCreation")
public LocalDateTime getDateCreation () {
    return dateCreation;
}
@Column(name = "dateModification")
public LocalDateTime getDateModification () {
    return dateModification;
}
@Column(name = "statusBd")
public String getStatusBd () {
    return statusBd;
}
    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setCodeService(int CodeService) {
        this.CodeService = CodeService;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStatusService(Boolean StatusService) {
        this.StatusService = StatusService;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setFraisService(int FraisService) {
        this.FraisService = FraisService;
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
