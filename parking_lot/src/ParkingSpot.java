public interface ParkingSpot {
    boolean isAvailable();
    Vehicle parkedVehicle();
    ParkingSpotSize getSize();
    void occupy(final Vehicle vehicle);
    void vacate();
}
