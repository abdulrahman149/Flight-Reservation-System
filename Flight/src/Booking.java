import  java.util.*;

public class Booking {
    private int booking_id;
    payment payment;
    int numberOfSeats;
    Flight flight;
    List<String> seat_position;
    int passenger_id;
    static int counter=1;

    public Booking(int numberOfSeats, Flight flight, payment payment, List<String> seat_position,int passenger_id){
        this.numberOfSeats=numberOfSeats;
        this.flight=flight;
        this.payment=payment;
        this.seat_position=new ArrayList<>(seat_position);
        this.passenger_id=passenger_id;
        setBooking_id();
    }

    public void setBooking_id() {
        this.booking_id = counter;
        counter++;
    }

    public int getBooking_id(){
        return this.booking_id;
    }

    public void setBooking_id(int id){
        this.booking_id=id;
    }



}
