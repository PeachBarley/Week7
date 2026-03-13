import java.util.Date;
public class FlightInstance {
    private Date departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft;
    private Flight flight;
    public FlightInstance(Date departureTime, String gate, FlightStatus status,
                          Aircraft aircraft, Flight flight) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.status = status;
        this.aircraft = aircraft;
        this.flight = flight;
    }
    public boolean cancel() {
        status = FlightStatus.Cancelled;
        System.out.println("Flight " + flight.getFlightNumber() + " has been cancelled.");
        return true;
    }
    public void updateStatus(FlightStatus status) {
        this.status = status;
    }
    public Aircraft getAircraft() {
        return aircraft;
    }
    public Flight getFlight() {
        return flight;
    }
    public FlightStatus getStatus() {
        return status;
    }
}