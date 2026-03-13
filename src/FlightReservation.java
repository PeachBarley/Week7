import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class FlightReservation {
    private String reservationNumber;
    private FlightInstance flight;
    private Map<Passenger, FlightSeat> seatMap;
    private Date creationDate;
    private ReservationStatus status;
    private Payment payment;
    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight = flight;
        this.seatMap = new HashMap<>();
        this.creationDate = new Date();
        this.status = ReservationStatus.Requested;
    }
    public boolean addPassenger(Passenger passenger, FlightSeat seat) {
        if (seat.isReserved()) {
            System.out.println("Seat " + seat.getSeatNumber() + " is already reserved.");
            return false;
        }
        seat.reserve();
        seatMap.put(passenger, seat);
        return true;
    }
    public double calculateTotalFare() {
        double total = 0;
        for (FlightSeat seat : seatMap.values()) {
            total += seat.getFare();
        }
        return total;
    }
    public boolean confirmReservation() {
        if (seatMap.isEmpty()) {
            System.out.println("No passengers added.");
            return false;
        }
        this.payment = new Payment(calculateTotalFare());
        payment.pay();
        status = ReservationStatus.Confirmed;
        return true;
    }
    public void cancelReservation() {
        status = ReservationStatus.Cancelled;
    }
    public ReservationStatus getStatus() {
        return status;
    }
    public String getReservationNumber() {
        return reservationNumber;
    }
    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }
}
