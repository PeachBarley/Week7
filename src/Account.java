public class Account {
    private String id;
    private String password;
    private AccountStatus status;
    public Account(String id, String password, AccountStatus status) {
        this.id = id;
        this.password = password;
        this.status = status;
    }
    public boolean resetPassword(String newPassword) {
        if (status != AccountStatus.Active) {
            return false;
        }
        this.password = newPassword;
        return true;
    }
    public String getId() {
        return id;
    }
}
