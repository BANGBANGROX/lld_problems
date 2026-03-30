public class Truck implements Vehicle {
    private final String vehicleNumber;
    private final VehicleSize vehicleSize;

    public Truck(final String vehicleNumber, final VehicleSize vehicleSize) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleSize = vehicleSize;
    }

    @Override
    public String getVehicleNumber() {
        return this.vehicleNumber;
    }

    @Override
    public VehicleSize getSize() {
        return this.vehicleSize;
    }
}
