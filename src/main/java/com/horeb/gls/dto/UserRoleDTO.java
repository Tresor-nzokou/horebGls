package com.horeb.gls.dto;

import java.time.LocalDateTime;

public class UserRoleDTO {

    private String userId;
    private String roleId;
    private LocalDateTime dateAttribution;

    public UserRoleDTO() {
    }

    public UserRoleDTO(String userId, String roleId, LocalDateTime dateAttribution) {
        this.userId = userId;
        this.roleId = roleId;
        this.dateAttribution = dateAttribution;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public LocalDateTime getDateAttribution() {
        return dateAttribution;
    }

    public void setDateAttribution(LocalDateTime dateAttribution) {
        this.dateAttribution = dateAttribution;
    }

    @Override
    public String toString() {
        return "UserRoleDTO{" +
                "userId='" + userId + '\'' +
                ", roleId='" + roleId + '\'' +
                ", dateAttribution=" + dateAttribution +
                '}';
    }
}
