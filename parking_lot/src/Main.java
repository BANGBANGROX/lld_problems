import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final ParkingManager parkingManager = new ParkingManager(
                Map.of(
                        VehicleSize.SMALL, List.of(new SmallParkingSpot(ParkingSpotSize.SMALL)),
                        VehicleSize.MEDIUM, List.of(new MediumParkingSpot(ParkingSpotSize.MEDIUM)),
                        VehicleSize.LARGE, List.of(new LargeParkingSpot(ParkingSpotSize.LARGE))
                ),
                new HashMap<>()
        );
        final FareCalculator fareCalculator = new FareCalculator(
                List.of(new PeakFareCalculationStrategy())
        );
        final ParkingLot parkingLot = new ParkingLot(
                parkingManager,
                fareCalculator
        );

        final Vehicle bike = new Bike("1245", VehicleSize.SMALL);
        final Ticket bikeTicket = parkingLot.occupy(bike);
        final Vehicle car = new Car("3456", VehicleSize.MEDIUM);
        final Ticket carTicket = parkingLot.occupy(car);
        final Vehicle truck = new Truck("7890", VehicleSize.LARGE);
        final Ticket truckTicket = parkingLot.occupy(truck);

        Thread.sleep(10);

        parkingLot.vacate(bikeTicket);
        parkingLot.vacate(carTicket);
        parkingLot.vacate(truckTicket);
    }
}