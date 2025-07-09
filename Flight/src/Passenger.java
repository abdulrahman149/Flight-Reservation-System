import java.util.*;

public class Passenger extends User {
    Scanner scanner=new Scanner(System.in);
    private int id;
    String mobile_number;
    private static int counter=1;
    boolean validInput=false;
    public Passenger(String name,String username, String password, String mobile_number){
        super(name,username,password);
        this.mobile_number=mobile_number;
        setid();
    }

    public void display_flight_plane(List<Flight> flights){
        System.out.println("Enter Flight number: ");
        String flightnum=scanner.nextLine();
        for(Flight flight:flights){
            if(flight.Flight_number.equals(flightnum)){
                flight.plane.display_seat_map();
                break;
            }
        }
    }

    public void search_flight(List<Flight> flights){
        System.out.println("Enter Departure Airport:");
        String deptair= scanner.nextLine();
        System.out.println("Enter Arrival Airport:");
        String arrair= scanner.nextLine();
        boolean found=false;
        for(Flight flight:flights){
            if(flight.departure_airport.name.equalsIgnoreCase(deptair) && flight.arrival_airport.name.equalsIgnoreCase(arrair)){
                found=true;
                System.out.println("Flight number: "+flight.Flight_number);
                System.out.println("Flight departure date: "+flight.departure_date);
                System.out.println("Flight arrival date: "+flight.arrival_date);
                System.out.println("Flight Airline: "+flight.Airline.name);
                System.out.println("Flight Airplane type: "+flight.Airplane_type);
                System.out.println("First-Class ticket price: "+flight.Airline.first_class_price);
                System.out.println("Business-Class ticket price: "+flight.Airline.business_class_price);
                System.out.println("Economy-Class ticket price: "+flight.Airline.economy_class_price);
                System.out.println("Available seats: ");
                flight.counter();
                System.out.println("--------------------------------------------------------------------------");
            }
        }
        if(!found)
            System.out.println("No flights found");
    }

    public void book_flight(List<Flight> flights,List<Booking> bookings){
        List<String> seats_id=new ArrayList<>();
        double payment_amount=0;
        System.out.println("Enter Flight number to Book: ");
        String flight_num= scanner.nextLine();
        for(Flight flight:flights){
            if(flight.Flight_number.equals(flight_num)){
                flight.plane.display_seat_map();
                System.out.println("How many seats do you want to book: ");
                int num_of_seats=0;
                while(!validInput){
                    try{

                        num_of_seats=scanner.nextInt();
                        scanner.nextLine();
                        validInput=true;
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! That's not an integer.");
                        scanner.next();
                    }
                }
                validInput=false;
                boolean check=false;
                int row;
                int column;
                for(int i=0;i<num_of_seats;i++){
                    do{
                        check=false;
                        System.out.println("Enter seat position to book: ");
                        String seatid= scanner.nextLine();
                        char rowChar = seatid.charAt(0);
                        row = rowChar - 'A';
                        column = Integer.parseInt(seatid.substring(1)) - 1;
                        if(row<0|| row>flight.plane.rows||column<0||column>flight.plane.columns){
                            System.out.println("Invalid seat selection");
                            check=true;
                            continue;
                        }
                        Seat seat=flight.plane.plane_map[row][column];
                        if(seat.status=='X'){
                            System.out.println("Seat already booked");
                            check=true;
                            continue;
                        }
                        else{
                            if(row<5)
                                payment_amount=payment_amount+flight.Airline.first_class_price;
                            else if(row<12)
                                payment_amount=payment_amount+flight.Airline.business_class_price;
                            else
                                payment_amount=payment_amount+flight.Airline.economy_class_price;
                            seat.status='X';
                            seat.setPassenger_id(this.id);
                            System.out.println("Seat "+seatid+" booked");
                            seats_id.add(seatid);
                        }
                    }while(check);
                }
                System.out.println("Total Amount to pay before taxes: "+payment_amount);
                payment_amount=payment_amount+payment_amount*0.1;
                System.out.println("Total Amount after 10% taxes: "+payment_amount);
                System.out.println("Enter payment method:\nCredit Card\nDebit Card\nDigital Wallet");
                String payment_method= scanner.nextLine();
                payment payment=new payment(payment_method,payment_amount);
                Booking booking=new Booking(num_of_seats,flight,payment,seats_id,this.id);
                bookings.add(booking);
                System.out.println("Booking is successful");
                break;
            }
        }
    }

    public void show_bookings(List<Booking> bookings){
        boolean found=false;
        for(Booking booking:bookings){
            if(booking.passenger_id==this.id){
                found=true;
                System.out.println("Booking id: "+booking.getBooking_id());
                System.out.println("Name: "+this.name);
                System.out.println("-----------------------");
                System.out.println("Flight details: ");
                System.out.println("Flight number: "+booking.flight.Flight_number);
                System.out.println("Departure date: "+booking.flight.departure_date);
                System.out.println("Arrival date: "+booking.flight.arrival_date);
                System.out.println("Departure Airport: "+booking.flight.departure_airport.name);
                System.out.println("Arrival Airport: "+booking.flight.arrival_airport.name);
                System.out.println("Airline: "+booking.flight.Airline.name);
                System.out.println("Airplane type: "+booking.flight.Airplane_type);
                System.out.println("-----------------------");
                System.out.println("Total price: "+booking.payment.payment_amount);
                System.out.println("Payment id: "+booking.payment.payment_id);
                System.out.println("Payment method: "+booking.payment.method);
                System.out.println("============================================================");
            }
        }
        if(!found){
            System.out.println("No Bookings Found");
        }
    }

    public void delete_booking(List<Flight> flights,List<Booking> bookings){
        System.out.println("Enter booking Id");
        int bookingid=scanner.nextInt();
        scanner.nextLine();
        Booking booking_tocancel=null;
        for(Booking booking:bookings){
            if(booking.getBooking_id()==bookingid){
                booking_tocancel=booking;
                break;
            }
        }
        if (booking_tocancel == null) {
            System.out.println("No booking found with ID: " + bookingid);
            return;
        }
        Flight flight=booking_tocancel.flight;
        for(String seatid:booking_tocancel.seat_position){
            char rowChar = seatid.charAt(0);
            int row = rowChar - 'A';
            int column = Integer.parseInt(seatid.substring(1)) - 1;

            Seat seat = flight.plane.plane_map[row][column];
            seat.status = 'O';
        }
        bookings.remove(booking_tocancel);
        System.out.println("Booking ID: " + bookingid + " has been successfully canceled.");
    }

    public void setUsername(String username) {
        super.setUsername(username);
    }

    public void setPassword(String password) {
        super.setPassword(password);
    }

    public void setid(){
        this.id=counter;
        counter++;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getusername(){
        return super.username;
    }

    public String getpassword(){
        return super.password;
    }

    public int getId(){
        return this.id;
    }

}
