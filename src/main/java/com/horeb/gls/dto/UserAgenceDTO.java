package com.horeb.gls.dto;

public class UserAgenceDTO {

    private String userId;
    private String agenceId;

    public UserAgenceDTO() {
    }

    public UserAgenceDTO(String userId, String agenceId) {
        this.userId = userId;
        this.agenceId = agenceId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAgenceId() {
        return agenceId;
    }

    public void setAgenceId(String agenceId) {
        this.agenceId = agenceId;
    }

    @Override
    public String toString() {
        return "UserAgenceDTO{" +
                "userId='" + userId + '\'' +
                ", agenceId='" + agenceId + '\'' +
                '}';
    }
}
