import java.util.List;

public class BookingSystem {
    private final BookingManager bookingManager;
    private final PaymentManager paymentManager;

    public BookingSystem(BookingManager bookingManager, PaymentManager paymentManager) {
        this.bookingManager = bookingManager;
        this.paymentManager = paymentManager;
    }

    public List<Screening> listScreenings(final Movie movie) {
        return bookingManager.listScreenings(movie);
    }

    public void lockSeats(final Screening screening, final List<Seat> seats, final User user)  {
        bookingManager.lockSeats(screening, seats, user);
    }

    public Ticket createTicket(final Screening screening, final List<Seat> seats, final User user) {
        long totalPrice = 0;

        for (final Seat seat : seats) {
            totalPrice += seat.getPrice();
        }

        return new Ticket(
                screening,
                seats,
                totalPrice,
                user
        );
    }

    public void executeBooking(final Ticket ticket, final PaymentMethod paymentMethod) {
        paymentManager.executePayment(ticket, paymentMethod);

        try {
            bookingManager.bookSeats(ticket.getScreening(), ticket.getSeats(), ticket.getUser());
        } catch (final Exception exception) {
            System.out.println("Booking failed, money will be refunded");
        }
    }
}
