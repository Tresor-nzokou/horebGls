package com.horeb.gls.dto;

public class UserDTO {
private String userName;
private String password;

public UserDTO() {
}
public UserDTO(String userName, String password) {
	
	this.setUserName(userName);
	this.setPassword(password);
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
@Override
public String toString() {
    return "UserDto{" +
            "userName='" + userName + '\'' +
            ", password='****'" +     // mask for safety
            '}';
}

}
