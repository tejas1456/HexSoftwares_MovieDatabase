package MovieDatabaseProject;

import java.util.ArrayList;
import java.util.Scanner;

class Movie {
    String title;
    String genre;
    int year;
    double rating;

    Movie(String title, String genre, int year, double rating) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }

    void display() {
        System.out.println("\nTitle: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Year: " + year);
        System.out.println("Rating: " + rating);
        System.out.println("----------------------");
    }
}

public class MovieDatabase {

    static ArrayList<Movie> movies = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MOVIE DATABASE =====");
            System.out.println("1. Add Movie");
            System.out.println("2. Search Movie");
            System.out.println("3. Display All Movies");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addMovie(sc);
                    break;

                case 2:
                    searchMovie(sc);
                    break;

                case 3:
                    displayMovies();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addMovie(Scanner sc) {
        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter genre: ");
        String genre = sc.nextLine();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        System.out.print("Enter rating: ");
        double rating = sc.nextDouble();
        sc.nextLine();

        movies.add(new Movie(title, genre, year, rating));
        System.out.println("Movie added successfully!");
    }

    static void searchMovie(Scanner sc) {
        System.out.print("Enter movie name to search: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Movie m : movies) {
            if (m.title.equalsIgnoreCase(name)) {
                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Movie not found!");
        }
    }

    static void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("No movies in database.");
            return;
        }

        for (Movie m : movies) {
            m.display();
        }
    }
}