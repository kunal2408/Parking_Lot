import enums.SpotType;
import enums.VehicleType;

public class Main {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot();

        ParkingFloor floor = new ParkingFloor();
        floor.addSpot(new ParkingSpot(SpotType.CAR));
        floor.addSpot(new ParkingSpot(SpotType.BIKE));

        parkingLot.addFloor(floor);

        Vehicle car = new Vehicle("MH12AB1234", VehicleType.CAR);
        Vehicle bike = new Vehicle("MH12XY5678", VehicleType.BIKE);

        Ticket carTicket = parkingLot.parkVehicle(car);
        Ticket bikeTicket = parkingLot.parkVehicle(bike);

        parkingLot.exitVehicle(carTicket.getTicketId());
    }
}
