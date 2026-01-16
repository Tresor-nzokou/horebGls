package com.horeb.gls.dto;

import java.time.LocalDate;

public class ClientDTO {
	private String nom;
    private String email;
    private String numeroIdentite;
    private int telephone;
    private LocalDate dateInscription;
    
    public ClientDTO(String nom, String email, String numeroIdentite, int telephone,LocalDate dateInscription) {
    	this.setNom(nom);
    	this.setEmail(email);
    	this.setNumeroIdentite(numeroIdentite);
    	this.setTelephone(telephone);
    	this.setDateInscription(dateInscription);
    }

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNumeroIdentite() {
		return numeroIdentite;
	}

	public void setNumeroIdentite(String numeroIdentite) {
		this.numeroIdentite = numeroIdentite;
	}

	public int getTelephone() {
		return telephone;
	}

	public void setTelephone(int telephone) {
		this.telephone = telephone;
	}

	public LocalDate getDateInscription() {
		return dateInscription;
	}

	public void setDateInscription(LocalDate dateInscription) {
		this.dateInscription = dateInscription;
	}

	 @Override
	    public String toString() {
	        return "ClientDTO{" +
	                "nom='" + nom + '\'' +
	                ", email='" + email + '\'' +
	                ", numeroIdentite='" + numeroIdentite + '\'' +
	                ", telephone=" + telephone +
	                ", dateInscription=" + dateInscription +
	                '}';
	    }
}
