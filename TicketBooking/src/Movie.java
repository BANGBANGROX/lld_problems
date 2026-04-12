import java.util.UUID;

public class Movie {
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public MovieGenre getMovieGenre() {
        return movieGenre;
    }

    private final String id;
    private final String name;
    private final MovieGenre movieGenre;

    public Movie(String name, MovieGenre movieGenre) {
        this.name = name;
        this.movieGenre = movieGenre;
        this.id = UUID.randomUUID().toString();
    }
}
