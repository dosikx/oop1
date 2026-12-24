OOP Assignment 1 — Flight & Airport Management System
Course:Object-Oriented Programming (Java)
Group: IT-2608
Variant: 4 (Flight / Airport)
What the Program Does
The application models flights (Flight) and an airport container (Airport) managing a fixed-capacity array of flights:
Flight: encapsulates flight fields (including a unique auto-generated ID, flight number/route, ticket price, and boarding status), validates inputs with IllegalArgumentException, provides constructors chained with this(...), getters/setters, behavior methods, and an overridden toString().
Airport: stores Flight objects in an array, supports adding flights, removing by ID, searching, statistics/filtering methods, and handles full or empty array cases.
Main: demonstrates the features of Flight and Airport without user input (no Scanner), including catching invalid values with try/catch.
FlightTest: runs automated checks covering normal cases, boundary values, and invalid inputs (PASS / FAIL).

Project Structure
src/Flight.java

src/Airport.java

src/Main.java

src/FlightTest.java

How to Run
Open the project in IntelliJ IDEA.

Run src/Main.java to see the demonstration and validation output.

Run src/FlightTest.java to run the test checks (PASS / FAIL).

Or via terminal in the project root:
javac -d out src/*.java
java -cp out Main
java -cp out FlightTest
