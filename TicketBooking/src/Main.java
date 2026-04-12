import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class Main {
    public static void main(final String[] args) {
        final ConcurrentHashMap<Movie, List<Screening>> movieListConcurrentHashMap = new ConcurrentHashMap<>();
        final Movie movie = new Movie("Om Shanti Om", MovieGenre.THRILLER);
        final User user = new User("Noob", "noob@gmail.com");

        movieListConcurrentHashMap.put(movie, List.of(
                new Screening(new Hall(List.of(new Seat(SeatType.BUDGET, 100))), movie, System.currentTimeMillis(), System.currentTimeMillis() + 10 * 60 * 60 * 1000),
                new Screening(new Hall(List.of(new Seat(SeatType.COMFORT, 200))), movie, System.currentTimeMillis(), System.currentTimeMillis() + 10 * 60 * 60 * 1000)
        ));

        final BookingManager bookingManager = new BookingManager(movieListConcurrentHashMap);
        final PaymentManager paymentManager = new PaymentManager();
        final BookingSystem bookingSystem = new BookingSystem(bookingManager, paymentManager);

        List<Screening> screenings = bookingSystem.listScreenings(movie);

        System.out.println(screenings.size() + " found for " + movie.getName());

        final Screening screening = screenings.getFirst();
        final List<Seat> possibleSeats = screening.getHall().getSeats().subList(0, 1);

        bookingSystem.lockSeats(screening, possibleSeats, user);

        System.out.println(possibleSeats.size() + " seats locked");

        final Ticket ticket = bookingSystem.createTicket(screening, possibleSeats, user);

        System.out.println("Ticket of price " + ticket.getTotalPrice() + " created");

        bookingSystem.executeBooking(ticket, new CashPaymentMethod());
    }
}