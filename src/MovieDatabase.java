import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MovieDatabase {
    private final List<Movie> movies = new ArrayList<>();
    private int nextId = 1;

    public Movie addMovie(String title, String genre, int releaseYear, double rating, String director) {
        Movie movie = new Movie(nextId++, title, genre, releaseYear, rating, director);
        movies.add(movie);
        return movie;
    }

    public List<Movie> search(String query) {
        String normalizedQuery = query.trim().toLowerCase(Locale.ROOT);
        if (normalizedQuery.isEmpty()) {
            return Collections.emptyList();
        }

        List<Movie> matches = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                    || movie.getGenre().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                    || movie.getDirector().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                matches.add(movie);
            }
        }
        return matches;
    }

    public Movie findById(int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    public List<Movie> getAllMovies() {
        return Collections.unmodifiableList(movies);
    }
}
