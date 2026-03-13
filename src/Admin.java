public class Admin extends Person {
    public Admin(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    @Override
    public void showRole() {
        System.out.println("Admin is: " + name);
    }
    public void cancelFlight(FlightInstance instance) {
        instance.cancel();
    }
}