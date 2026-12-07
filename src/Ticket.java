/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Extra feature class: represents an admission ticket with its own ID,
 * type, price and a used flag so the same ticket cannot be consumed twice.
 */
public class Ticket {
    // Unique ticket identifier
    private final int ticketId;
    // Ticket description, e.g. Day-Pass-Adult
    private String ticketType;
    // Ticket price
    private double price;
    // True once the ticket has been scanned and consumed 
    private boolean isUsed;

    /**
     * Constructs a new, unused ticket.
     *
     * @param ticketId unique ticket ID
     * @param ticketType ticket description
     * @param price ticket price
     */
    public Ticket(int ticketId, String ticketType, double price) {
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.price = price;
        this.isUsed = false;
    }

    /** 
     * Marks the ticket as used, or warns if it has already been consumed. 
    */
    public void useTicket() {
        if (!isUsed) {
            isUsed = true;
            System.out.println("[TICKET-USE] Ticket ID:" + ticketId + " has been consumed.");
        } else {
            System.out.println("[TICKET-WARN] This ticket already used!");
        }
    }

    // Getters

    // @return the ticket's unique ID 
    public int getTicketId() {
        return ticketId;
    }

    // @return the ticket description
    public String getTicketType() {
        return ticketType;
    }

    // @return the ticket price/
    public double getPrice() {
        return price;
    }

    // @return true if the ticket has already been used
    public boolean getIsUsed(){
        return isUsed;
    }

    /**
     * Returns a readable one-line summary of the ticket for console output.
     *
     * @return a string containing the ticket's details
     */
    @Override
    public String toString(){
        return "Ticket{ID:" + ticketId + ", Type:'" + ticketType + "', Price:" + price + ", Used:" + isUsed + "}";
    }
}
