public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport("Nursultan Nazarbayev International Airport", 3);

        Flight f1 = new Flight("KC-101", "Almaty", 25000.0, 40, true);
        Flight f2 = new Flight("LH-648", "Frankfurt", 180000.0);
        Flight f3 = new Flight("FZ-712", "Dubai", 95000.0, 15, false);
        Flight f4 = new Flight("TK-355", "Istanbul", 110000.0, 30, true);

        System.out.println("=== Adding flights ===");
        System.out.println("Add f1: " + airport.addFlight(f1));
        System.out.println("Add f2: " + airport.addFlight(f2));
        System.out.println("Add f3: " + airport.addFlight(f3));
        System.out.println("Add f4 (expected false - full): " + airport.addFlight(f4));

        System.out.println("\n=== All flights ===");
        airport.printAllFlights();

        System.out.println("\n=== Behaviour methods ===");
        System.out.println("Reserve 5 seats on f1: " + f1.reserveSeats(5));
        System.out.println("Reserve 10 seats on f3 (boarding closed -> false): " + f3.reserveSeats(10));
        f2.applyDiscount(10.0);
        System.out.println("f2 after 10% discount: " + f2);
        f1.closeBoarding();
        System.out.println("f1 after closing boarding: " + f1);

        System.out.println("\n=== Statistics, filter and search ===");
        System.out.println("Average ticket price: " + airport.averageTicketPrice());
        Flight[] openFlights = airport.getOpenBoardingFlights();
        System.out.println("Open boarding flights count: " + openFlights.length);
        System.out.println("Find by ID " + f2.getId() + ": " + airport.findById(f2.getId()));

        System.out.println("\n=== Remove by ID ===");
        System.out.println("Remove f1 (id=" + f1.getId() + "): " + airport.removeById(f1.getId()));
        System.out.println("Flights after removal:");
        airport.printAllFlights();

        System.out.println("\n=== Validation checks with try/catch ===");
        try {
            new Flight("BAD-1", "London", -500.0, 20, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid price: " + e.getMessage());
        }

        try {
            f2.setAvailableSeats(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid seats: " + e.getMessage());
        }
    }
}