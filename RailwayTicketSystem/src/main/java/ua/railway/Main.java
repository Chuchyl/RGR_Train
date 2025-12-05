package ua.railway;

import ua.railway.exceptions.RailwaySystemException;
import ua.railway.models.Ticket;
import ua.railway.patterns.observers.EmailNotificationService;
import ua.railway.services.RailwaySystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== RAILWAY TICKET SYSTEM START ===");

        RailwaySystem system = RailwaySystem.getInstance();
        system.addObserver(new EmailNotificationService());

        try {
            System.out.println("\n1. Buying Standard Ticket...");
            Ticket t1 = system.buyTicket("IC705", "Ivan Petrenko", "AB123456", false);
            System.out.println("Success: " + t1);

            System.out.println("\n2. Buying Student Ticket...");
            Ticket t2 = system.buyTicket("NE001", "Olga Koval", "STU98765", true);
            System.out.println("Success: " + t2);

            System.out.println("\n3. Simulating Error...");
            system.buyTicket("WRONG_ID", "Test", "000", false);

        } catch (RailwaySystemException e) {
            System.err.println("ERROR CAUGHT: " + e.getMessage());
        }

        System.out.println("\n=== SYSTEM FINISHED ===");
    }
}