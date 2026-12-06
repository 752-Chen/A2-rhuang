public class Ticket {
    private final int ticketId;
    private String ticketType;
    private double price;
    private boolean isUsed;

    public Ticket(int ticketId, String ticketType, double price) {
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.price = price;
        this.isUsed = false;
    }

    public void useTicket() {
        if (!isUsed) {
            isUsed = true;
            System.out.println("[TICKET-USE] Ticket ID:" + ticketId + " has been consumed.");
        } else {
            System.out.println("[TICKET-WARN] This ticket already used!");
        }
    }

    // Getters
    public int getTicketId() { 
        return ticketId; 
    }

    public String getTicketType() { 
        return ticketType; 
    }

    public double getPrice() { 
        return price; 
    }

    public boolean getIsUsed(){
        return isUsed;
    }

    @Override 
    public String toString(){
        return "Ticket{ID:" + ticketId + ", Type:'" + ticketType + "', Price:" + price + ", Used:" + isUsed + "}";
    }
}
