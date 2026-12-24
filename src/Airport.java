public class Airport {
    private final String name;
    private final Flight[] flights;
    private int count;

    public Airport(String name, int capacity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Airport name must not be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name.trim();
        this.flights = new Flight[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return flights.length;
    }

    public boolean addFlight(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight must not be null");
        }
        if (count >= flights.length) {
            System.out.println("Airport schedule is full. Cannot add flight: " + flight.getFlightNumber());
            return false;
        }
        flights[count] = flight;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    flights[j] = flights[j + 1];
                }
                flights[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Flight findById(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                return flights[i];
            }
        }
        return null;
    }

    public double averageTicketPrice() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += flights[i].getTicketPrice();
        }
        return sum / count;
    }

    public Flight[] getOpenBoardingFlights() {
        int matching = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].isBoardingOpen()) {
                matching++;
            }
        }
        Flight[] result = new Flight[matching];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].isBoardingOpen()) {
                result[idx++] = flights[i];
            }
        }
        return result;
    }

    public void printAllFlights() {
        if (count == 0) {
            System.out.println("No flights in " + name + ".");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("  " + flights[i]);
        }
    }
}