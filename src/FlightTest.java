public class FlightTest {
    public static void main(String[] args) {
        // 1. normalCases
        Flight normalFlight = new Flight("KC-202", "Shymkent", 30000.0, 25, true);
        check("Normal: destination is saved", "Shymkent".equals(normalFlight.getDestination()));
        check("Normal: reserveSeats decreases available seats", normalFlight.reserveSeats(5) && normalFlight.getAvailableSeats() == 20);
        normalFlight.applyDiscount(20.0);
        check("Normal: 20% discount updates price to 24000.0", Math.abs(normalFlight.getTicketPrice() - 24000.0) < 1e-6);

        // 2. Boundary cases
        Airport emptyAirport = new Airport("Empty Airport", 2);
        check("Boundary: average price on empty airport is 0.0", emptyAirport.averageTicketPrice() == 0.0);
        check("Boundary: remove missing ID returns false", !emptyAirport.removeById(12345));

        Flight zeroSeatFlight = new Flight("KC-999", "Aktau", 40000.0, 0, true);
        check("Boundary: 0 available seats is allowed", zeroSeatFlight.getAvailableSeats() == 0);
        check("Boundary: reserving 1 seat when 0 available returns false", !zeroSeatFlight.reserveSeats(1));

        emptyAirport.addFlight(zeroSeatFlight);
        emptyAirport.addFlight(new Flight("KC-888", "Atyrau", 35000.0, 10, true));
        check("Boundary: adding beyond capacity returns false", !emptyAirport.addFlight(new Flight("KC-777", "Oral", 32000.0, 10, true)));

        // 3. Invalid cases
        boolean threwInvalidPrice = false;
        try {
            new Flight("XX-1", "Berlin", 0.0, 10, true);
        } catch (IllegalArgumentException e) {
            threwInvalidPrice = true;
        }
        check("Invalid: zero price throws IllegalArgumentException", threwInvalidPrice);

        boolean threwEmptyNumber = false;
        try {
            new Flight("  ", "Paris", 50000.0, 10, true);
        } catch (IllegalArgumentException e) {
            threwEmptyNumber = true;
        }
        check("Invalid: blank flight number throws IllegalArgumentException", threwEmptyNumber);
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}