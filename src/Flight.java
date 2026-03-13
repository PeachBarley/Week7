import java.util.ArrayList;
import java.util.List;
public class Flight {
    private String flightNumber;
    private Airport departure;
    private Airport arrival;
    private int durationInMinutes;
    private List<FlightInstance> flightInstances = new ArrayList<>();
    public Flight(String flightNumber, Airport departure, Airport arrival, int durationInMinutes) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.durationInMinutes = durationInMinutes;
    }
    public void addFlightInstance(FlightInstance instance) {
        flightInstances.add(instance);
    }
    public String getFlightNumber() {
        return flightNumber;
    }
    public Airport getDeparture() {
        return departure;
    }
    public Airport getArrival() {
        return arrival;
    }
    public List<FlightInstance> getFlightInstances() {
        return flightInstances;
    }
}