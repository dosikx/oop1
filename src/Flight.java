public class Flight {
    private static int nextId = 1;

    private final int id;
    private String flightNumber;
    private String destination;
    private double ticketPrice;
    private int availableSeats;
    private boolean boardingOpen;

    public Flight(String flightNumber, String destination, double ticketPrice, int availableSeats, boolean boardingOpen) {
        this.id = nextId++;
        setFlightNumber(flightNumber);
        setDestination(destination);
        setTicketPrice(ticketPrice);
        setAvailableSeats(availableSeats);
        this.boardingOpen = boardingOpen;
    }

    public Flight(String flightNumber, String destination, double ticketPrice) {
        this(flightNumber, destination, ticketPrice, 50, true);
    }

    public int getId() {
        return id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Flight number must not be empty");
        }
        this.flightNumber = flightNumber.trim();
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination must not be empty");
        }
        this.destination = destination.trim();
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Ticket price must be positive");
        }
        this.ticketPrice = ticketPrice;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        if (availableSeats < 0) {
            throw new IllegalArgumentException("Available seats cannot be negative");
        }
        this.availableSeats = availableSeats;
    }

    public boolean isBoardingOpen() {
        return boardingOpen;
    }

    //here book the seats
    public boolean reserveSeats(int seats) {
        if (seats <= 0) {
            throw new IllegalArgumentException("Seats to reserve must be positive");
        }
        if (!boardingOpen || seats > availableSeats) {
            return false;
        }
        availableSeats -= seats;
        return true;
    }

    // use discount
    public void applyDiscount(double percent) {
        if (percent < 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount percent must be in [0, 100)");
        }
        this.ticketPrice = this.ticketPrice * (1.0 - percent / 100.0);
    }

    // CLose
    public void closeBoarding() {
        this.boardingOpen = false;
    }

    @Override
    public String toString() {
        String boarding = boardingOpen ? "OPEN" : "CLOSED";
        return "Flight{id=" + id +
                ", number='" + flightNumber + '\'' +
                ", to='" + destination + '\'' +
                ", price=" + ticketPrice +
                ", seats=" + availableSeats +
                ", boarding=" + boarding + "}";
    }
}