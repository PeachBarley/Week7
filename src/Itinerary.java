import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class Itinerary {
    private String customerId;
    private Airport startingAirport;
    private Airport finalAirport;
    private Date creationDate;
    private List<FlightReservation> reservations = new ArrayList<>();
    public Itinerary(String customerId, Airport startingAirport, Airport finalAirport) {
        this.customerId = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport = finalAirport;
        this.creationDate = new Date();
    }
    public void addReservation(FlightReservation reservation) {
        reservations.add(reservation);
    }
    public List<FlightReservation> getReservations() {
        return reservations;
    }
    public boolean makeReservation() {
        return !reservations.isEmpty();
    }
    public boolean makePayment() {
        for (FlightReservation reservation : reservations) {
            if (reservation.getStatus() != ReservationStatus.Confirmed) {
                return false;
            }
        }
        return true;
    }
}