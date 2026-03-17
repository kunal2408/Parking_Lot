import java.util.*;

class ParkingLot {

    private List<ParkingFloor> floors = new ArrayList<>();
    private Map<String, Ticket> activeTickets = new HashMap<>();

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.getFreeSpot(vehicle);

            if (spot != null) {
                spot.parkVehicle(vehicle);

                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = new Ticket(ticketId, spot);

                activeTickets.put(ticketId, ticket);
                System.out.println("Vehicle parked. Ticket: " + ticketId);
                return ticket;
            }
        }

        System.out.println("No spot available");
        return null;
    }

    public void exitVehicle(String ticketId) {

        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            System.out.println("Invalid ticket");
            return;
        }

        ParkingSpot spot = ticket.getSpot();
        spot.removeVehicle();
        ticket.closeTicket();
        activeTickets.remove(ticketId);

        System.out.println("Vehicle exited. Spot freed.");
    }
}
