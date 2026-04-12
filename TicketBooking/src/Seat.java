import java.util.UUID;

public class Seat {
    public SeatType getSeatType() {
        return seatType;
    }

    public long getPrice() {
        return price;
    }

    public long getLockReleaseAt() {
        return lockReleaseAt;
    }

    private final SeatType seatType;
    private final long price;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    private User user;

    public String getId() {
        return id;
    }

    private final String id;

    public SeatStatus getSeatStatus() {
        if (seatStatus == SeatStatus.LOCKED && System.currentTimeMillis() >= getLockReleaseAt()) {
            setSeatStatus(SeatStatus.AVAILABLE);
            setLockReleaseAt(0);
        }

        return seatStatus;
    }

    public void setSeatStatus(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }

    private SeatStatus seatStatus;

    public void setLockReleaseAt(long lockReleaseAt) {
        this.lockReleaseAt = lockReleaseAt;
    }

    private long lockReleaseAt;

    public Seat(SeatType seatType, long price) {
        this.seatType = seatType;
        this.price = price;
        this.seatStatus = SeatStatus.AVAILABLE;
        this.id = UUID.randomUUID().toString();
    }
}

