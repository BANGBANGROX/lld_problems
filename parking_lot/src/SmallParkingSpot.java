public class SmallParkingSpot implements ParkingSpot {
    private final ParkingSpotSize parkingSpotSize;
    private Vehicle parkedVehicle;

    public SmallParkingSpot(final ParkingSpotSize parkingSpotSize) {
        this.parkingSpotSize = parkingSpotSize;
    }

    @Override
    public boolean isAvailable() {
        return this.parkedVehicle() == null;
    }

    @Override
    public Vehicle parkedVehicle() {
        return this.parkedVehicle;
    }

    @Override
    public ParkingSpotSize getSize() {
        return this.parkingSpotSize;
    }

    @Override
    public void occupy(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }

    @Override
    public void vacate() {
        this.parkedVehicle = null;
    }
}
