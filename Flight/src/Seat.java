public class Seat {
    public char status;
    private int passenger_id;
    public String seat_class;

    public Seat(char status, String seat_class){
        this.seat_class=seat_class;
        this.status=status;
    }

    public void setPassenger_id(int passenger_id) {
        this.passenger_id = passenger_id;
    }
}
