package com.day2proj2phase1;

public class App 
{
    public static void main(String[] args)
    {

        // Creating Users
        User user1 = new User(
                101,
                "Pree",
                "pree@gmail.com"
        );

        User user2 = new User(
                102,
                "Rahul",
                "rahul@gmail.com"
        );

        // Creating Tickets
        Ticket ticket1 = new Ticket(
                1,
                "Login Issue",
                "Unable to login with valid credentials",
                "Open",
                user1
        );

        Ticket ticket2 = new Ticket(
                2,
                "Page Crash",
                "Dashboard page crashes frequently",
                "In Progress",
                user2
        );

        Ticket ticket3 = new Ticket(
                3,
                "Database Error",
                "Data not saving into database",
                "Closed",
                user1
        );

        // Display Ticket Details
        System.out.println("===== Ticket 1 Details =====");
        ticket1.displayDetails();

        System.out.println("\n===== Ticket 2 Details =====");
        ticket2.displayDetails();

        System.out.println("\n===== Ticket 3 Details =====");
        ticket3.displayDetails();
    }
}