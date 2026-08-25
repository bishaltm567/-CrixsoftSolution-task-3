public class Movie {
    private final int id;
    private final String title;
    private final String genre;
    private final int releaseYear;
    private final double rating;
    private final String director;

    public Movie(int id, String title, String genre, int releaseYear, double rating, String director) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.director = director;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public String getDirector() {
        return director;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s (%d) | %s | Rating: %.1f/10 | Director: %s",
                id, title, releaseYear, genre, rating, director);
    }
}
