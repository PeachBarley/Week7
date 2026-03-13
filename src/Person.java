public abstract class Person {
    protected String name;
    protected Address address;
    protected String email;
    protected String phone;
    protected Account account;
    public Person(String name, Address address, String email, String phone, Account account) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }
    public abstract void showRole();
    public String getName() {
        return name;
    }
}