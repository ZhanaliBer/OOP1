public class MovieTicket {
    private static int nextId = 1;
    private final int id;
    private String movieTitle;
    private final int seatNumber;
    private double price;
    private boolean booked;

    public MovieTicket(String movieTitle, int seatNumber, double price) {
        setMovieTitle(movieTitle);
        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Seat number must be positive");
        }
        this.seatNumber = seatNumber;
        setPrice(price);
        this.booked = false;
        this.id = nextId++;
    }

    public MovieTicket(String movieTitle, int seatNumber) {
        this(movieTitle, seatNumber, 2500.0);
    }

    public int getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title must not be empty");
        }
        this.movieTitle = movieTitle.trim();
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a finite non-negative number");
        }
        this.price = price;
    }

    public boolean isBooked() {
        return booked;
    }

    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    public boolean cancelBooking() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }

    public void applyDiscount(double percent) {
        if (!Double.isFinite(percent) || percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        setPrice(price * (1 - percent / 100));
    }

    @Override
    public String toString() {
        return "Ticket #" + id + ": " + movieTitle + ", seat " + seatNumber
                + ", price " + price + " KZT, " + (booked ? "booked" : "available");
    }
}
