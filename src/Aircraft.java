import java.util.ArrayList;
import java.util.List;
public class Aircraft {
    private String name;
    private String model;
    private int manufacturingYear;
    private List<FlightSeat> seats = new ArrayList<>();
    public Aircraft(String name, String model, int manufacturingYear) {
        this.name = name;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
    }
    public void addSeat(FlightSeat seat) {
        seats.add(seat);
    }
    public List<FlightSeat> getSeats() {
        return seats;
    }
    public String getName() {
        return name;
    }
}