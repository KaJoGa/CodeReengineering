package video_store;

public class Movie {
    public static final int CHILDRENS = 2;
    public static final int REGULAR = 0;
    public static final int NEW_RELEASE = 1;

    private String title;
    
    // Fix: Primitive Obsession
    // The primitive int priceCode is now encapsulated inside a Price strategy object.
    private Price price;

    public Movie(String title, int priceCode) {
        this.title = title;
        setPriceCode(priceCode);
    }

    public int getPriceCode() {
        return price.getPriceCode();
    }

    public void setPriceCode(int arg) {
        switch (arg) {
            case REGULAR:
                price = new RegularPrice();
                break;
            case CHILDRENS:
                price = new ChildrensPrice();
                break;
            case NEW_RELEASE:
                price = new NewReleasePrice();
                break;
            default:
                throw new IllegalArgumentException("Incorrect Price Code");
        }
    }

    public String getTitle() {
        return title;
    }

    // Fix: Feature Envy
    // Moved the charge calculation here (which then delegates to Price)
    // because the calculation depends entirely on the movie's price strategy.
    public double getCharge(int daysRented) {
        return price.getCharge(daysRented);
    }

    // Fix: Feature Envy
    // Moved the frequent renter point logic here, delegating to the Price strategy.
    public int getFrequentRenterPoints(int daysRented) {
        return price.getFrequentRenterPoints(daysRented);
    }
}
