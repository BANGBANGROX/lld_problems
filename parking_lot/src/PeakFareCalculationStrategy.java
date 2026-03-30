public class PeakFareCalculationStrategy implements FareCalculationStrategy {
    @Override
    public double calculateFare(final Ticket ticket) {
        return 50 * (ticket.getExitTime() - ticket.getEntryTime());
    }
}
