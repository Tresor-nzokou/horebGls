package com.horeb.gls.dto;

public class UserAgenceServicesDTO {

    private String userId;
    private String agenceServicesId;

    public UserAgenceServicesDTO() {
    }

    public UserAgenceServicesDTO(String userId, String agenceServicesId) {
        this.userId = userId;
        this.agenceServicesId = agenceServicesId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAgenceServicesId() {
        return agenceServicesId;
    }

    public void setAgenceServicesId(String agenceServicesId) {
        this.agenceServicesId = agenceServicesId;
    }

    @Override
    public String toString() {
        return "UserAgenceServicesDTO{" +
                "userId='" + userId + '\'' +
                ", agenceServicesId='" + agenceServicesId + '\'' +
                '}';
    }
}
