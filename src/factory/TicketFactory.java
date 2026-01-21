package factory;

import model.entity.*;

/**
 * Factory Method Pattern for creating different types of tickets.
 * Part of Factory layer - encapsulates object creation logic.
 * Demonstrates Dependency Inversion Principle (DIP).
 */
public class TicketFactory {
    
    public enum TicketClass {
        AC, SLEEPER, GENERAL
    }

    public static Ticket createTicket(TicketClass ticketClass, String ticketId, 
                                     String trainNumber, String passengerName, 
                                     String seatNumber, double basePrice) {
        if (ticketClass == null) {
            throw new IllegalArgumentException("Ticket class cannot be null");
        }

        switch (ticketClass) {
            case AC:
                return new ACTicket(ticketId, trainNumber, passengerName, seatNumber, basePrice);
            
            case SLEEPER:
                return new SleeperTicket(ticketId, trainNumber, passengerName, seatNumber, basePrice);
            
            case GENERAL:
                return new GeneralTicket(ticketId, trainNumber, passengerName, seatNumber, basePrice);
            
            default:
                throw new IllegalArgumentException("Unknown ticket class: " + ticketClass);
        }
    }

    public static Ticket createTicket(String ticketClassStr, String ticketId, 
                                     String trainNumber, String passengerName, 
                                     String seatNumber, double basePrice) {
        try {
            TicketClass ticketClass = TicketClass.valueOf(ticketClassStr.toUpperCase());
            return createTicket(ticketClass, ticketId, trainNumber, passengerName, seatNumber, basePrice);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid ticket class: " + ticketClassStr);
        }
    }
}
