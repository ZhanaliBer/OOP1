public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema(3);
        System.out.println("=== Empty cinema ===");
        cinema.printAll();
        System.out.println("Average price: " + cinema.averagePrice());
        System.out.println("Available: " + cinema.countAvailable());
        System.out.println("Search missing ticket: " + cinema.searchById(999));
        System.out.println("Remove missing ticket: " + cinema.removeById(999));

        MovieTicket first = new MovieTicket("Interstellar", 1, 3000);
        MovieTicket second = new MovieTicket("Inception", 2);
        MovieTicket third = new MovieTicket("Dune", 3, 2000);
        System.out.println("\n=== Add tickets ===");
        System.out.println("Added first: " + cinema.add(first));
        System.out.println("Duplicate added: " + cinema.add(first));
        System.out.println("Added second: " + cinema.add(second));
        System.out.println("Added third: " + cinema.add(third));
        System.out.println("Tickets: " + cinema.getSize() + "/" + cinema.getCapacity());
        System.out.println("Added beyond capacity: "
                + cinema.add(new MovieTicket("Arrival", 4)));
        cinema.printAll();

        System.out.println("\n=== Ticket details ===");
        System.out.println("ID: " + first.getId());
        System.out.println("Movie: " + first.getMovieTitle());
        System.out.println("Seat: " + first.getSeatNumber());
        System.out.println("Price: " + first.getPrice());
        System.out.println("Booked: " + first.isBooked());
        first.setMovieTitle("Interstellar IMAX");
        first.setPrice(4000);
        System.out.println("Updated: " + first);
        first.applyDiscount(25);
        System.out.println("After 25% discount: " + first.getPrice());

        System.out.println("\n=== Booking ===");
        System.out.println("Book: " + first.book());
        System.out.println("Book again: " + first.book());
        System.out.println("Available: " + cinema.countAvailable());
        System.out.println("Cancel: " + first.cancelBooking());
        System.out.println("Cancel again: " + first.cancelBooking());
        System.out.println("Available: " + cinema.countAvailable());
        System.out.println("Average price: " + cinema.averagePrice());

        System.out.println("\n=== Search and remove ===");
        System.out.println("Found: " + cinema.searchById(second.getId()));
        System.out.println("Removed: " + cinema.removeById(second.getId()));
        System.out.println("Search after removal: " + cinema.searchById(second.getId()));
        cinema.printAll();

        System.out.println("\n=== Validation ===");
        try {
            new MovieTicket("Invalid", 0, 1500);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            first.setPrice(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            first.applyDiscount(101);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Program completed.");
    }
}
