import java.util.List;
import java.util.Scanner;

public class Main {
    private static final int MIN_YEAR = 1888;
    private static final int MAX_YEAR = 2100;

    public static void main(String[] args) {
        MovieDatabase database = new MovieDatabase();
        seedMovies(database);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu(database.getAllMovies().size());
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1" -> addMovie(scanner, database);
                    case "2" -> searchMovies(scanner, database);
                    case "3" -> displayMovieDetails(scanner, database);
                    case "4" -> displayAllMovies(database);
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option. Choose a menu number.");
                }
            }
        }
        System.out.println("Movie database closed.");
    }

    private static void printMenu(int movieCount) {
        System.out.println("\n=== MOVIE DATABASE ===");
        System.out.println("Movies stored: " + movieCount);
        System.out.println("1. Add a new movie");
        System.out.println("2. Search movies");
        System.out.println("3. Display movie details");
        System.out.println("4. Display all movies");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addMovie(Scanner scanner, MovieDatabase database) {
        System.out.println("\n--- Add New Movie ---");
        String title = readRequiredText(scanner, "Title: ");
        String genre = readRequiredText(scanner, "Genre: ");
        int year = readInt(scanner, "Release year: ", MIN_YEAR, MAX_YEAR);
        double rating = readDouble(scanner, "Rating (0-10): ", 0, 10);
        String director = readRequiredText(scanner, "Director: ");

        Movie movie = database.addMovie(title, genre, year, rating, director);
        System.out.println("Movie added with ID " + movie.getId() + ".");
    }

    private static void searchMovies(Scanner scanner, MovieDatabase database) {
        System.out.print("\nSearch by title, genre, or director: ");
        List<Movie> matches = database.search(scanner.nextLine());
        if (matches.isEmpty()) {
            System.out.println("No matching movies found.");
            return;
        }
        System.out.println("Matches:");
        matches.forEach(System.out::println);
    }

    private static void displayMovieDetails(Scanner scanner, MovieDatabase database) {
        int id = readInt(scanner, "\nEnter movie ID: ", 1, Integer.MAX_VALUE);
        Movie movie = database.findById(id);
        if (movie == null) {
            System.out.println("No movie found with ID " + id + ".");
            return;
        }

        System.out.println("\n--- Movie Details ---");
        System.out.println("ID: " + movie.getId());
        System.out.println("Title: " + movie.getTitle());
        System.out.println("Genre: " + movie.getGenre());
        System.out.println("Release year: " + movie.getReleaseYear());
        System.out.printf("Rating: %.1f/10%n", movie.getRating());
        System.out.println("Director: " + movie.getDirector());
    }

    private static void displayAllMovies(MovieDatabase database) {
        System.out.println("\n--- All Movies ---");
        if (database.getAllMovies().isEmpty()) {
            System.out.println("The database is empty.");
            return;
        }
        database.getAllMovies().forEach(System.out::println);
    }

    private static String readRequiredText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(Scanner scanner, String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= minimum && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Keep the menu active until valid input is entered.
            }
            System.out.println("Enter a whole number from " + minimum + " to " + maximum + ".");
        }
    }

    private static double readDouble(Scanner scanner, String prompt, double minimum, double maximum) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value >= minimum && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Keep the menu active until valid input is entered.
            }
            System.out.println("Enter a number from " + minimum + " to " + maximum + ".");
        }
    }

    private static void seedMovies(MovieDatabase database) {
        database.addMovie("Inception", "Science Fiction", 2010, 8.8, "Christopher Nolan");
        database.addMovie("The Shawshank Redemption", "Drama", 1994, 9.3, "Frank Darabont");
        database.addMovie("Spirited Away", "Animation", 2001, 8.6, "Hayao Miyazaki");
    }
}
