package video_store;

public class Rental {
    private Movie movie;
    private int daysRented;

    public Rental(Movie movie, int daysRented) {
        this.movie = movie;
        this.daysRented = daysRented;
    }

    public int getDaysRented() {
        return daysRented;
    }

    public Movie getMovie() {
        return movie;
    }

    // Fix: Feature Envy
    // The calculation logic belongs here in Rental (delegating to Movie) 
    // because it uses Rental's own daysRented data, rather than being calculated inside Customer.
    public double getCharge() {
        return movie.getCharge(daysRented);
    }

    // Fix: Feature Envy
    // Moved from Customer to Rental.
    public int getFrequentRenterPoints() {
        return movie.getFrequentRenterPoints(daysRented);
    }
}
