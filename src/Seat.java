public class Seat {
    protected String seatNumber;
    protected SeatType type;
    protected SeatClass seatClass;
    public Seat(String seatNumber, SeatType type, SeatClass seatClass) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.seatClass = seatClass;
    }
    public String getSeatNumber() {
        return seatNumber;
    }
    public SeatClass getSeatClass() {
        return seatClass;
    }
}