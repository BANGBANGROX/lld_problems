import java.util.List;

public class FareCalculator {
    private final List<FareCalculationStrategy> strategies;

    public FareCalculator(final List<FareCalculationStrategy> strategies) {
        this.strategies = strategies;
    }

    public double calculateFare(final Ticket ticket) {
        return strategies.getFirst().calculateFare(ticket);
    }
}
