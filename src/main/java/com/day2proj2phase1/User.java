package com.day2proj2phase1;

public class User {
private int userID;
private String userName;
private String email;
public User(int userID, String userName, String email) {
    this.userID = userID;
    this.userName = userName;
    this.email = email;
}
public int getUserID() {
    return userID;
}
public String getUserName() {
    return userName;
}
public String getEmail() {
    return email;
}
public void setUserID(int userID) {
    this.userID = userID;
}
public void setUserName(String userName) {
    this.userName = userName;
}
public void setEmail(String email) {
    this.email = email;
}
public void displayDetails() {
        System.out.println("User ID: " + userID);
        System.out.println("User Name: " + userName);
        System.out.println("Email: " + email);
    }
}
