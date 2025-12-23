public class Movie {
    private String title;
    private double price;
    private int duration;

    public Movie(String title, double price, int duration) {
        this.title = title;
        this.price = price;
        this.duration = duration;
    }


    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public int getDuration() {
        return duration;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void showInfo() {
        System.out.println(
                "Movie: " + title +
                        ", Price: " + price +
                        ", Duration: " + duration + " min"
        );
    }
}