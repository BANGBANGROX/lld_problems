import java.util.UUID;

public class ParkingLot {
    private final ParkingManager parkingManager;
    private final FareCalculator fareCalculator;

    public ParkingLot(ParkingManager parkingManager, FareCalculator fareCalculator) {
        this.parkingManager = parkingManager;
        this.fareCalculator = fareCalculator;
    }

    public Ticket occupy(final Vehicle vehicle) {
        final ParkingSpot parkingSpot = parkingManager.findParkingSpotForVehicle(vehicle);

        if (parkingSpot == null) {
            throw new RuntimeException("No spot available");
        }

        final Ticket ticket = new Ticket(
                UUID.randomUUID().toString(),
                vehicle,
                parkingSpot,
                System.currentTimeMillis(),
                -1
        );

        parkingManager.parkVehicle(ticket);

        return ticket;
    }

    public void vacate(final Ticket ticket) {
        ticket.setExitTime(System.currentTimeMillis());

        final double fare = fareCalculator.calculateFare(ticket);

        System.out.println("Fare = " + fare + " for vehicle " + ticket.getVehicle().getVehicleNumber() + " " +
                "and type " + ticket.getVehicle().getSize());

        payFare(fare);
        parkingManager.vacate(ticket.getVehicle());
    }

    private void payFare(final double fare) {
        System.out.println("Fare paid!");
    }
}
