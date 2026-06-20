package video_store;

// Fix: Switch Statements (Replace Type Code with State/Strategy)
// We extracted the pricing and frequent renter points logic from Customer into this Price hierarchy.
// This eliminates the switch statement based on movie types and adheres to the Open/Closed Principle.
public abstract class Price {
    abstract int getPriceCode();
    
    abstract double getCharge(int daysRented);
    
    // Default implementation for frequent renter points
    public int getFrequentRenterPoints(int daysRented) {
        return 1;
    }
}

class RegularPrice extends Price {
    int getPriceCode() { return Movie.REGULAR; }
    
    double getCharge(int daysRented) {
        double result = 2;
        if (daysRented > 2)
            result += (daysRented - 2) * 1.5;
        return result;
    }
}

class ChildrensPrice extends Price {
    int getPriceCode() { return Movie.CHILDRENS; }
    
    double getCharge(int daysRented) {
        double result = 1.5;
        if (daysRented > 3)
            result += (daysRented - 3) * 1.5;
        return result;
    }
}

class NewReleasePrice extends Price {
    int getPriceCode() { return Movie.NEW_RELEASE; }
    
    double getCharge(int daysRented) {
        return daysRented * 3;
    }
    
    @Override
    public int getFrequentRenterPoints(int daysRented) {
        // Bonus for new release rented more than 1 day
        return (daysRented > 1) ? 2 : 1;
    }
}
