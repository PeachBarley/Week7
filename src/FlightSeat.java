public class FlightSeat extends Seat {
    private double fare;
    private boolean reserved;
    public FlightSeat(String seatNumber, SeatType type, SeatClass seatClass, double fare) {
        super(seatNumber, type, seatClass);
        this.fare = fare;
        this.reserved = false;
    }
    public double getFare() {
        return fare;
    }
    public boolean isReserved() {
        return reserved;
    }
    public void reserve() {
        reserved = true;
    }
}