import java.util.Map;

public class BaseFareCalculationStrategy implements FareCalculationStrategy {
    private static final Map<VehicleSize, Long> costMap = Map.of(
            VehicleSize.SMALL, 20L,
            VehicleSize.MEDIUM, 30L,
            VehicleSize.LARGE, 40L
    );

    @Override
    public double calculateFare(final Ticket ticket) {
        return costMap.get(ticket.getVehicle().getSize()) * (ticket.getExitTime() - ticket.getEntryTime());
    }
}
