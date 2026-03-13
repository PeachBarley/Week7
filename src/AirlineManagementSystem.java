import java.util.Date;
public class AirlineManagementSystem {
    public static void main(String[] args) {
        Address tashkentAddress = new Address(
                "Hamid Olimjon",
                "Tashkent",
                "Tashkent",
                "000000",
                "Uzbekistan");
        Address dubaiAddress = new Address(
                "Minato",
                "Tokyo",
                "Tokyo",
                "100000",
                "Japan");
        Airport tashkent = new Airport("Uzbekistan Airways", tashkentAddress, "UA");
        Airport dubai = new Airport("Japan Airways", dubaiAddress, "JA");
        System.out.println("Airports: ");
        System.out.println(tashkent.getName() + " (" + tashkent.getCode() + ")");
        System.out.println(dubai.getName() + " (" + dubai.getCode() + ")");
        System.out.println();
        Aircraft aircraft = new Aircraft("Shark", "Crocodile", 2018);
        FlightSeat seat1 = new FlightSeat("1B", SeatType.Regular, SeatClass.Business, 5000);
        FlightSeat seat2 = new FlightSeat("1F", SeatType.Regular, SeatClass.FirstClass, 12000);
        FlightSeat seat3 = new FlightSeat("1E", SeatType.Regular, SeatClass.Economy, 300);
        aircraft.addSeat(seat1);
        aircraft.addSeat(seat2);
        aircraft.addSeat(seat3);
        System.out.println("Aircraft: " + aircraft.getName());
        System.out.println("Total seats in aircraft: " + aircraft.getSeats().size());
        System.out.println();
        Flight flight = new Flight("777", tashkent, dubai, 180);
        FlightInstance instance = new FlightInstance(
                new Date(),
                "A7",
                FlightStatus.Scheduled,
                aircraft,
                flight);
        flight.addFlightInstance(instance);
        tashkent.addFlight(flight);
        System.out.println("Flight created: " + flight.getFlightNumber());
        System.out.println("From: " + flight.getDeparture().getName());
        System.out.println("To: " + flight.getArrival().getName());
        System.out.println("Instances of this flight: " + flight.getFlightInstances().size());
        System.out.println("Flights registered in departure airport: " + tashkent.getFlights().size());
        System.out.println();
        Account customerAccount = new Account("cust001", "12345", AccountStatus.Active);
        Account adminAccount = new Account("admin001", "admin123", AccountStatus.Active);
        Customer customer = new Customer(
                "Abbos",
                tashkentAddress,
                "abbos777@gmail.com",
                "+998941234567",
                customerAccount,
                "FF12345");
        Admin admin = new Admin(
                "Bobur",
                tashkentAddress,
                "bob@gmail.com",
                "+998901234567",
                adminAccount);
        System.out.println("Users created:");
        Person p1 = customer;
        Person p2 = admin;
        p1.showRole();
        p2.showRole();
        System.out.println();
        System.out.println("Password reset test:");
        boolean passwordChanged = customerAccount.resetPassword("newSecurePassword");
        System.out.println("Customer password reset success: " + passwordChanged);
        System.out.println();
        Passenger passenger1 = new Passenger("Abbos", "AD123456", new Date());
        Passenger passenger2 = new Passenger("Asilbek", "AD654321", new Date());
        System.out.println("Passengers created:");
        System.out.println(passenger1.getName() + ", passport: " + passenger1.getPassportNumber());
        System.out.println(passenger2.getName() + ", passport: " + passenger2.getPassportNumber());
        System.out.println();
        FlightReservation reservation = new FlightReservation("77", instance);
        System.out.println("Reservation created: " + reservation.getReservationNumber());
        System.out.println("Initial reservation status: " + reservation.getStatus());
        System.out.println();
        System.out.println("Adding passengers to reservation:");
        boolean added1 = reservation.addPassenger(passenger1, seat2);
        boolean added2 = reservation.addPassenger(passenger2, seat3);
        System.out.println("Passenger 1: " + added1);
        System.out.println("Passenger 2: " + added2);
        System.out.println("Passengers in reservation: " + reservation.getPassengers().size());
        System.out.println("Total fare: " + reservation.calculateTotalFare());
        System.out.println();
        System.out.println("Trying to reserve already reserved seat:");
        boolean duplicateSeat = reservation.addPassenger(
                new Passenger("Hasan", "ZX111222", new Date()),
                seat2);
        System.out.println("Duplicate seat reservation success: " + duplicateSeat);
        System.out.println();
        System.out.println("Confirming reservation:");
        boolean confirmed = reservation.confirmReservation();
        System.out.println("Reservation confirmation: " + confirmed);
        System.out.println("Reservation status after confirmation: " + reservation.getStatus());
        System.out.println();
        Itinerary itinerary = new Itinerary("CUST-1", tashkent, dubai);
        itinerary.addReservation(reservation);
        customer.addItinerary(itinerary);
        System.out.println("Itinerary created and assigned to customer");
        System.out.println("Customer itineraries count: " + customer.getItineraries().size());
        System.out.println("Itinerary has reservations: " + itinerary.getReservations().size());
        System.out.println("Reservation result: " + itinerary.makeReservation());
        System.out.println("Payment result: " + itinerary.makePayment());
        System.out.println();
        System.out.println("Updating flight status:");
        instance.updateStatus(FlightStatus.Delayed);
        System.out.println("Flight status after update: " + instance.getStatus());
        System.out.println();
        System.out.println("Admin cancels flight:");
        admin.cancelFlight(instance);
        System.out.println("Flight status after cancellation: " + instance.getStatus());
        System.out.println();
        System.out.println("Cancelling reservation manually:");
        reservation.cancelReservation();
        System.out.println("Reservation status after cancellation: " + reservation.getStatus());
        System.out.println();
    }
}