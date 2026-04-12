import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class BookingManager {
    private final ConcurrentHashMap<Movie, List<Screening>> movieScreeningsConcurrentHashMap;

    public BookingManager(ConcurrentHashMap<Movie, List<Screening>> movieScreeningsConcurrentHashMap) {
        this.movieScreeningsConcurrentHashMap = movieScreeningsConcurrentHashMap;
    }

    public List<Screening> listScreenings(final Movie movie) {
        return movieScreeningsConcurrentHashMap.get(movie);
    }

    public void lockSeats(final Screening screening, final List<Seat> seats, final User user) {
        // Lock the screening to ensure atomicity for the whole set
        synchronized (screening) {
            // 1. Validate ALL seats first
            for (final Seat seat : seats) {
                if (!isSeatAvailable(seat)) {
                    throw new RuntimeException("One or more seats are unavailable");
                }
            }

            // 2. If all pass, lock ALL seats
            for (final Seat seat : seats) {
                seat.setSeatStatus(SeatStatus.LOCKED);
                seat.setLockReleaseAt(System.currentTimeMillis() + 300000);
                seat.setUser(user);
            }
        }
    }

    public void bookSeats(final Screening screening, final List<Seat> seats, final User user) {
        validateScreeningSeats(screening, seats);

        synchronized (screening) {
            for (final Seat seat : seats) {
                if (seat.getSeatStatus() != SeatStatus.LOCKED || !Objects.equals(user.getId(), seat.getUser().getId())) {
                    throw new RuntimeException("Seat was not locked by the same user");
                } else {
                    seat.setSeatStatus(SeatStatus.BOOKED);
                }
            }
        }
    }

    private void validateScreeningSeats(final Screening screening, final List<Seat> seats) {
        for (final Seat seat : seats) {
            if (!screening.getHall().getSeats().contains(seat)) {
                throw new RuntimeException("Seat not available in the screening");
            }
        }
    }

    private boolean isSeatAvailable(final Seat seat) {
        return seat.getSeatStatus() == SeatStatus.AVAILABLE ||
                (seat.getSeatStatus() == SeatStatus.LOCKED && seat.getLockReleaseAt() >= System.currentTimeMillis());
    }
}
