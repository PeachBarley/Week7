import java.util.ArrayList;
import java.util.List;
public class Customer extends Person {
    private String frequentFlyerNumber;
    private List<Itinerary> itineraries = new ArrayList<>();
    public Customer(String name, Address address, String email, String phone,
                    Account account, String frequentFlyerNumber) {
        super(name, address, email, phone, account);
        this.frequentFlyerNumber = frequentFlyerNumber;
    }
    @Override
    public void showRole() {
        System.out.println("Customer is: " + name);
    }
    public void addItinerary(Itinerary itinerary) {
        itineraries.add(itinerary);
    }
    public List<Itinerary> getItineraries() {
        return itineraries;
    }
}