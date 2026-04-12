import java.util.List;
import java.util.UUID;

public class Ticket {
    public String getId() {
        return id;
    }

    public Screening getScreening() {
        return screening;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    private final String id;
    private final Screening screening;
    private final List<Seat> seats;
    private final long totalPrice;

    public User getUser() {
        return user;
    }

    private final User user;

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    private TicketStatus ticketStatus;


    public Ticket(Screening screening, List<Seat> seats, long totalPrice, User user) {
        this.screening = screening;
        this.seats = seats;
        this.totalPrice = totalPrice;
        this.user = user;
        this.ticketStatus = TicketStatus.INIT;
        this.id = UUID.randomUUID().toString();
    }
}
