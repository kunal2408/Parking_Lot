import enums.TicketStatus;

import java.time.LocalDateTime;

class Ticket {

    private String ticketId;
    private LocalDateTime entryTime;
    private TicketStatus status;
    private ParkingSpot spot;

    public Ticket(String ticketId, ParkingSpot spot) {
        this.ticketId = ticketId;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void closeTicket() {
        status = TicketStatus.CLOSED;
    }
}
