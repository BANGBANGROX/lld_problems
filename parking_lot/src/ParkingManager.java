import java.util.List;
import java.util.Map;

public class ParkingManager {
    private final Map<VehicleSize, List<ParkingSpot>> availableSpotsMap;
    private final Map<Vehicle, ParkingSpot> parkedVehicleParkingSpotMap;

    public ParkingManager(Map<VehicleSize, List<ParkingSpot>> availableSpotsMap, Map<Vehicle, ParkingSpot> parkedVehicleParkingSpotMap) {
        this.availableSpotsMap = availableSpotsMap;
        this.parkedVehicleParkingSpotMap = parkedVehicleParkingSpotMap;
    }

    public ParkingSpot findParkingSpotForVehicle(final Vehicle vehicle) {
        for (final ParkingSpot parkingSpot : availableSpotsMap.get(vehicle.getSize())) {
            if (parkingSpot.isAvailable()) {
                return parkingSpot;
            }

            System.out.println("Parking spot " + parkingSpot.getSize() + " not available");
        }

        return null;
    }

    public void parkVehicle(final Ticket ticket) {
        parkedVehicleParkingSpotMap.put(ticket.getVehicle(), ticket.getParkingSpot());
        ticket.getParkingSpot().occupy(ticket.getVehicle());
    }

    public void vacate(final Vehicle vehicle) {
        final ParkingSpot parkingSpot = parkedVehicleParkingSpotMap.get(vehicle);

        parkingSpot.vacate();
        parkedVehicleParkingSpotMap.remove(vehicle);
    }
}
