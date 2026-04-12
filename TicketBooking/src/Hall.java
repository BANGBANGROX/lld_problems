import java.util.List;
import java.util.UUID;

public class Hall {
    public String getId() {
        return id;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    private final String id;
    private final List<Seat> seats;

    public Hall(List<Seat> seats) {
        this.seats = seats;
        this.id = UUID.randomUUID().toString();
    }
}
