import enums.SpotType;

class ParkingSpot {

    private SpotType spotType;
    private boolean isFree = true;
    private Vehicle vehicle;

    public ParkingSpot(SpotType spotType) {
        this.spotType = spotType;
    }

    public boolean canPark(Vehicle vehicle) {
        return isFree && spotType.name().equals(vehicle.getType().name());
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isFree = false;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isFree = true;
    }

    public boolean isFree() {
        return isFree;
    }
}
