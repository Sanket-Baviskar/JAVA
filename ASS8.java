import java.util.*;

class Movie {
    String title, genre;
    double rating;
    int year;

    Movie(String t, String g, double r, int y) {
        title = t;
        genre = g;
        rating = r;
        year = y;
    }

    public String toString() {
        return String.format("%-10s %-8s %.1f %d", title, genre, rating, year);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Movie> l = new ArrayList<>();

        l.add(new Movie("Inception", "SciFi", 8.8, 2010));
        l.add(new Movie("Matrix", "SciFi", 8.7, 1999));
        l.add(new Movie("Titanic", "Romance", 7.9, 1997));
        l.add(new Movie("Joker", "Drama", 8.4, 2019));

        int c = 0;

        while (c != 5) {
            System.out.println("1 Rating 2 Year 3 Genre 4 Best 5 Exit");
            c = s.nextInt();

            if (c == 1) {
                l.sort((a, b) -> Double.compare(b.rating, a.rating));
                for (Movie movie : l) {
                    System.out.println(movie);
                }
            } else if (c == 2) {
                l.sort((a, b) -> Integer.compare(a.year, b.year));
                for (Movie movie : l) {
                    System.out.println(movie);
                }
            } else if (c == 3) {
                System.out.println("Enter genre:");
                String g = s.next();

                for (Movie movie : l) {
                    if (movie.genre.equalsIgnoreCase(g)) {
                        System.out.println(movie);
                    }
                }
            } else if (c == 4) {
                for (int i = 0; i < l.size(); i++) {
                    boolean found = false;

                    for (int j = 0; j < l.size(); j++) {
                        if (l.get(i).genre.equalsIgnoreCase(l.get(j).genre)
                                && l.get(j).rating > l.get(i).rating) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println(l.get(i));
                    }
                }
            } else if (c != 5) {
                System.out.println("Invalid choice!");
            }
        }

        s.close();
    }
}