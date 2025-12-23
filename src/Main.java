public class Main {
    public static void main(String[] args) {


        Movie movie1 = new Movie("Inception", 2500, 148);
        Movie movie2 = new Movie("Interstellar", 3000, 169);

        Viewer viewer1 = new Viewer("Amina", 5000);
        Viewer viewer2 = new Viewer("Alex", 2000);

        Cinema cinema = new Cinema("Chaplin Cinema");


        cinema.addMovie(movie1);
        cinema.addMovie(movie2);


        cinema.showMovies();


        cinema.bookTicket(viewer1, movie1);
        cinema.bookTicket(viewer2, movie2);


        System.out.println(
                "Is movie1 more expensive than movie2? " +
                        (movie1.getPrice() > movie2.getPrice())
        );
    }
}