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
        validateScreeningSeats(screening, seats);

        boolean allPass = true;

        for (final Seat seat : seats) {
            synchronized (seat) {
                if (seat.getSeatStatus() != SeatStatus.AVAILABLE) {
                    allPass = false;
                    break;
                } else {
                    seat.setSeatStatus(SeatStatus.LOCKED);
                    seat.setUser(user);
                    seat.setLockReleaseAt(System.currentTimeMillis() + 5 * 60 * 1000);
                }
            }
        }

        if (!allPass) {
            rollbackSeatLocking(seats, user);
            throw new RuntimeException("Seats couldn't be locked");
        }
    }

    public void bookSeats(final List<Seat> seats, final User user) {
        boolean allPass = true;

        for (final Seat seat : seats) {
            synchronized (seat) {
                if (seat.getSeatStatus() != SeatStatus.LOCKED || !Objects.equals(user.getId(), seat.getUser().getId())) {
                    allPass = false;
                    break;
                } else {
                    seat.setSeatStatus(SeatStatus.BOOKED);
                }
            }
        }

        if (!allPass) {
            rollbackSeatBooking(seats, user);
        }
    }

    private void rollbackSeatLocking(final List<Seat> seats, final User user) {
        for (final Seat seat : seats) {
            synchronized (seat) {
                if (seat.getSeatStatus() == SeatStatus.LOCKED && seat.getUser().getId().equals(user.getId())) {
                    seat.setSeatStatus(SeatStatus.AVAILABLE);
                    seat.setUser(null);
                }
            }
        }
    }

    private void rollbackSeatBooking(final List<Seat> seats, final User user) {
        for (final Seat seat : seats) {
            synchronized (seat) {
                if (seat.getSeatStatus() == SeatStatus.BOOKED && seat.getUser().getId().equals(user.getId())) {
                    seat.setSeatStatus(SeatStatus.AVAILABLE);
                    seat.setUser(null);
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
}
