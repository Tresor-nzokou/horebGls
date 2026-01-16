package com.horeb.gls.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user")
public class User {
 
	
private String userId;
private String userName;
private String password;
private LocalDateTime dateCreation;
private LocalDateTime dateModification;
private String statusBd = "Business_Status_StateDb_Create";

public User() {
    super();
}

public User(String userId, String userName, String password, LocalDateTime dateCreation, LocalDateTime dateModification,
        String statusBd) {
	this.userId=userId;
	this.userName=userName;
	this.password=password;
	 this.dateCreation = dateCreation;
     this.dateModification = dateModification;
     this.statusBd = statusBd;
}
@Id
@Column(name = "user_id")
public String getUserId() {
	return userId;
}

@Column(name="user_name")
public String getUserName() {
	return userName;
}

@Column(name="password")
public String getPassword() {
	return password;
}

public void setUserId(String userId) {
    this.userId = userId;
}
public void setUserName(String userName) {
    this.userName = userName;
}
public void setPassword(String password) {
    this.password = password;
}

@Column(name = "date_creation")
public LocalDateTime getDateCreation() {
    return dateCreation;
}

public void setDateCreation(LocalDateTime dateCreation) {
    this.dateCreation = dateCreation;
}

@Column(name = "date_modification")
public LocalDateTime getDateModification() {
    return dateModification;
}

public void setDateModification(LocalDateTime dateModification) {
    this.dateModification = dateModification;
}

@Column(name = "status_bd", length = 64)
public String getStatusBd() {
    return statusBd;
}

public void setStatusBd(String statusBd) {
    this.statusBd = statusBd;
}
}
