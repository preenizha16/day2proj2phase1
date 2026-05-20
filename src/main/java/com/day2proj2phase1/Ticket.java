package com.day2proj2phase1;

public class Ticket {
private int ticketID;
private String title;
private String description;
private String status;
 private User user;
 public Ticket(int ticketID, String title, String description, String status, User user) {
    this.ticketID = ticketID;
    this.title = title;
    this.description = description;
    this.status = status;
    this.user = user;
 }
 public int getTicketID() {
    return ticketID;
 }
 public String getTitle() {
    return title;
 }
 public String getDescription() {
    return description;
 }
 public String getStatus() {
    return status;
 }
 public User getUser() {
    return user;
 }
 public void setTicketID(int ticketID) {
    this.ticketID = ticketID;
 }
 public void setTitle(String title) {
    this.title = title;
 }
 public void setDescription(String description) {
    this.description = description;
 }
 public void setStatus(String status) {
    this.status = status;
 }
 public void setUser(User user) {
    this.user = user;
 }
 public void displayDetails() {
        System.out.println("Ticket ID: " + ticketID);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);

        System.out.println("\nAssigned User Details:");
        user.displayDetails();
    }
}
