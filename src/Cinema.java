import java.util.ArrayList;

public class Cinema {
    private String name;
    private ArrayList<Movie> movies;

    public Cinema(String name) {
        this.name = name;
        this.movies = new ArrayList<>();
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void showMovies() {
        System.out.println("Cinema: " + name);
        for (Movie movie : movies) {
            movie.showInfo();
        }
    }

    public void bookTicket(Viewer viewer, Movie movie) {
        if (viewer.pay(movie.getPrice())) {
            System.out.println(viewer.getName() +
                    " bought a ticket for " + movie.getTitle());
        } else {
            System.out.println(viewer.getName() +
                    " does not have enough money for " + movie.getTitle());
        }
    }
}