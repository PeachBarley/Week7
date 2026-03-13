import java.util.Date;
public class AirlineManagementSystem {
    public static void main(String[] args) {
        Address addr = new Address("Hamid Olimjon", "Tashkent", "Tashkent", "1223456", "Uzbekistan");
        Airport tashkent = new Airport("Tashkent Airport", addr, "1");
        Airport tokyo = new Airport("Tokyo Airport", addr, "2");
        Aircraft aircraft = new Aircraft("Plane", "Shark", 2018);
        FlightSeat s1 = new FlightSeat("1", SeatType.Regular, SeatClass.Business, 500);
        FlightSeat s2 = new FlightSeat("2", SeatType.Regular, SeatClass.FirstClass, 200);
        aircraft.addSeat(s1);
        aircraft.addSeat(s2);
        Flight flight = new Flight("777", tashkent, tokyo, 180);
        FlightInstance instance = new FlightInstance(
                new Date(),
                "7",
                FlightStatus.Scheduled,
                aircraft,
                flight);
        flight.addFlightInstance(instance);
        Customer customer = new Customer(
                "Abbos",
                addr,
                "abbos777@gmail.com",
                "+998941234567",
                new Account("123456", "12345", AccountStatus.Active),
                "123");
        Passenger passenger = new Passenger("Abbos", "AD123456", new Date());
        FlightReservation reservation = new FlightReservation("1234", instance);
        System.out.println("Searching flights from Tashkent to Tokyo");
        System.out.println("Flight found:");
        System.out.println("Flight Number: " + flight.getFlightNumber());
        System.out.println("Departure: 10:00 Arrival: 13:30");
        System.out.println("Available Seats: 7");
        reservation.addPassenger(passenger, s1);
        System.out.println("Passenger added:");
        System.out.println("Name: " + passenger.getName());
        System.out.println("Passport: " + passenger.getPassportNumber());
        System.out.println("Seat assigned:");
        System.out.println("Seat: " + s1.getSeatNumber());
        System.out.println("Class: " + s1.getSeatClass());
        System.out.println("Payment method: Credit Card");
        reservation.confirmReservation();
        System.out.println("Payment status: COMPLETED");
        System.out.println("Reservation created successfully!");
        System.out.println("Reservation Number: " + reservation.getReservationNumber());
        System.out.println("Notification sent via Email");
    }
}