public class Cinema {
    private final MovieTicket[] tickets;
    private int size;

    public Cinema(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        tickets = new MovieTicket[capacity];
        size = 0;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return tickets.length;
    }

    public boolean add(MovieTicket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket must not be null");
        }
        if (size == tickets.length || searchById(ticket.getId()) != null) {
            return false;
        }
        tickets[size] = ticket;
        size++;
        return true;
    }

    public MovieTicket searchById(int id) {
        for (int i = 0; i < size; i++) {
            if (tickets[i].getId() == id) {
                return tickets[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (tickets[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    tickets[j] = tickets[j + 1];
                }
                size--;
                tickets[size] = null;
                return true;
            }
        }
        return false;
    }

    public double averagePrice() {
        if (size == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += tickets[i].getPrice() / size;
        }
        return total;
    }

    public int countAvailable() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (!tickets[i].isBooked()) {
                count++;
            }
        }
        return count;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No tickets.");
        }
        for (int i = 0; i < size; i++) {
            System.out.println(tickets[i]);
        }
    }
}
