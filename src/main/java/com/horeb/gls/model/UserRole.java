package com.horeb.gls.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "UserRole")
public class UserRole {

    private String userRoleId;
    private User user;
    private Role role;
    private LocalDateTime dateAttribution;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statusBd = "Business_Status_StateDb_Create";

    public UserRole() {}

    public UserRole(String userRoleId, User user, Role role, LocalDateTime dateAttribution,
                    LocalDateTime dateCreation, LocalDateTime dateModification, String statusBd) {
        this.userRoleId = userRoleId;
        this.user = user;
        this.role = role;
        this.dateAttribution = dateAttribution;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
        this.statusBd = statusBd;
    }

    @Id
    @Column(name = "user_role_id", nullable = false)
    public String getUserRoleId() {
        return userRoleId;
    }

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    public User getUser() {
        return user;
    }

    @ManyToOne
    @JoinColumn(name = "role_id", referencedColumnName = "role_id")
    public Role getRole() {
        return role;
    }

    @Column(name = "date_attribution")
    public LocalDateTime getDateAttribution() {
        return dateAttribution;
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

    public void setUserRoleId(String userRoleId) {
        this.userRoleId = userRoleId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setDateAttribution(LocalDateTime dateAttribution) {
        this.dateAttribution = dateAttribution;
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
