import java.util.UUID;

public class Screening {
    public String getId() {
        return id;
    }

    public Hall getHall() {
        return hall;
    }

    public Movie getMovie() {
        return movie;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    private final String id;
    private final Hall hall;
    private final Movie movie;
    private final long startTime;
    private final long endTime;


    public Screening(Hall hall, Movie movie, long startTime, long endTime) {
        this.hall = hall;
        this.movie = movie;
        this.startTime = startTime;
        this.endTime = endTime;
        this.id = UUID.randomUUID().toString();
    }
}
