public class MovieTicketTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Normal cases ===");
        MovieTicket a = new MovieTicket("Interstellar", 1, 3000);
        MovieTicket b = new MovieTicket("Dune", 2);
        check("Constructor saves fields", a.getMovieTitle().equals("Interstellar")
                && a.getSeatNumber() == 1 && a.getPrice() == 3000);
        check("Overloaded constructor sets default price", b.getPrice() == 2500);
        check("IDs increase", b.getId() == a.getId() + 1);
        check("New ticket is available", !a.isBooked());
        check("Booking succeeds", a.book() && a.isBooked());
        check("Second booking fails", !a.book());
        check("Cancellation succeeds", a.cancelBooking() && !a.isBooked());
        check("Second cancellation fails", !a.cancelBooking());
        a.setMovieTitle("Interstellar IMAX");
        a.setPrice(4000);
        a.applyDiscount(25);
        check("Title, price and discount", a.getMovieTitle().equals("Interstellar IMAX")
                && a.getPrice() == 3000);

        Cinema cinema = new Cinema(2);
        check("Add two tickets", cinema.add(a) && cinema.add(b) && cinema.getSize() == 2);
        check("Search by ID", cinema.searchById(a.getId()) == a);
        check("Average price", cinema.averagePrice() == 2750);
        a.book();
        check("Count available", cinema.countAvailable() == 1);

        System.out.println("\n=== Boundary cases ===");
        check("Full cinema rejects new ticket", !cinema.add(new MovieTicket("Arrival", 3)));
        check("Remove first shifts second", cinema.removeById(a.getId())
                && cinema.getSize() == 1 && cinema.searchById(b.getId()) == b);
        check("Duplicate ID rejected", !cinema.add(b));
        check("Removed ID absent", cinema.searchById(a.getId()) == null);
        check("Remove last ticket", cinema.removeById(b.getId()) && cinema.getSize() == 0);
        check("Empty cinema statistics", cinema.averagePrice() == 0 && cinema.countAvailable() == 0);
        check("Empty cinema rejects removal", !cinema.removeById(b.getId()));
        check("Seat 1 and zero price accepted", new MovieTicket("Free show", 1, 0).getPrice() == 0);
        b.applyDiscount(0);
        check("Zero discount", b.getPrice() == 2500);
        b.applyDiscount(100);
        check("100 percent discount", b.getPrice() == 0);

        System.out.println("\n=== Invalid cases ===");
        try {
            new MovieTicket(" ", 1);
            check("Blank title rejected", false);
        } catch (IllegalArgumentException e) {
            check("Blank title rejected", true);
        }
        try {
            new MovieTicket("Dune", 0);
            check("Seat zero rejected", false);
        } catch (IllegalArgumentException e) {
            check("Seat zero rejected", true);
        }
        try {
            new MovieTicket("Dune", 1, -5);
            check("Negative price rejected", false);
        } catch (IllegalArgumentException e) {
            check("Negative price rejected", true);
        }
        try {
            b.setPrice(Double.NaN);
            check("NaN price rejected", false);
        } catch (IllegalArgumentException e) {
            check("NaN price rejected", b.getPrice() == 0);
        }
        try {
            b.setMovieTitle(null);
            check("Null title rejected", false);
        } catch (IllegalArgumentException e) {
            check("Null title rejected", b.getMovieTitle().equals("Dune"));
        }
        try {
            b.applyDiscount(101);
            check("Discount above 100 rejected", false);
        } catch (IllegalArgumentException e) {
            check("Discount above 100 rejected", true);
        }
        try {
            new Cinema(0);
            check("Zero capacity rejected", false);
        } catch (IllegalArgumentException e) {
            check("Zero capacity rejected", true);
        }
        try {
            cinema.add(null);
            check("Null ticket rejected", false);
        } catch (IllegalArgumentException e) {
            check("Null ticket rejected", true);
        }
        System.out.println("\nTotal: " + passed + " PASS, " + failed + " FAIL");
        if (failed > 0) {
            throw new AssertionError("Some checks failed");
        }
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }
}
