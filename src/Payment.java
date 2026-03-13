public class Payment {
    private double amount;
    private PaymentStatus status;
    public Payment(double amount) {
        this.amount = amount;
        this.status = PaymentStatus.Unpaid;
    }
    public boolean pay() {
        status = PaymentStatus.Completed;
        return true;
    }
    public PaymentStatus getStatus() {
        return status;
    }
}