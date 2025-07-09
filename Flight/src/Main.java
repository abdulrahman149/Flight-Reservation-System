import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        //File declaration
        String filename="Admin.csv";
        String Airlinefile="Airline.csv";
        String passengerfile="Passenger.csv";
        String airportfile="Airport.csv";
        String flightfile="Flight.csv";
        String bookingfile="Booking.csv";


        //lists
        List<Airport> airports=Filehandler.readairports(airportfile);
        List<Airline> Airlines=Filehandler.readAirlines(Airlinefile);
        List<Admin> admins=Filehandler.readAdmins(filename);
        List<Passenger> passengers=Filehandler.readPassengers(passengerfile);
        List<Flight> flights=Filehandler.readFlights(flightfile,airports,Airlines);
        List<Booking> bookings=Filehandler.readBookings(bookingfile,flights);


        //admin and passenger declare
        Usermanager usermanager=new Usermanager();
        Admin admin=null;
        Passenger passenger=null;

        //variables
        boolean main=true;
        int mainchoice=0;

        boolean passengermain=true;
        int passchoice=0;

        boolean adminmain=true;
        int adminchoice=0;

        int logchoice=0;
        boolean logmain=true;

        boolean validInput=false;

        while(main){
            System.out.println("Enter choice:\n1:Admin\n2:Passenger\n3:Close");
            while(!validInput){
                try{
                    System.out.println("Enter choice: ");
                    mainchoice=scanner.nextInt();
                    scanner.nextLine();
                    if(mainchoice > 3 && mainchoice < 1){
                        validInput = false;
                    }else{
                        validInput = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! That's not an integer.");
                    scanner.next();
                }
            }
            validInput=false;
            switch (mainchoice){
                case 1:
                    logmain=true;
                    System.out.println("Enter choice: ");
                    System.out.println("1: Log in\n2: Sign up");
                    while(!validInput){
                        try{
                            System.out.println("Enter choice: ");
                            logchoice=scanner.nextInt();
                            scanner.nextLine();
                            if(logchoice > 2 && logchoice < 1){
                                validInput = false;
                            }else{
                                validInput = true;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! That's not an integer.");
                            scanner.next();
                        }
                    }
                    validInput=false;
                    while (logmain){
                        switch (logchoice){
                            case 1:
                                admin=usermanager.admin_log_in(admins);
                                logmain=false;
                                break;
                            case 2:
                                admin=usermanager.admin_signup(admins);
                                if(admin!=null){
                                    admins.add(admin);
                                }
                                logmain=false;
                                break;
                            default:
                                break;
                        }
                    }
                    if(admin!=null){
                        System.out.println("Welcome "+admin.name);
                        adminmain=true;
                        while(adminmain){
                            System.out.println("Enter choice:" );
                            System.out.println("1: Add Airport");
                            System.out.println("2: Remove Airport");
                            System.out.println("3: Display Airports Info");
                            System.out.println("4: Add Flights");
                            System.out.println("5: Display Flights");
                            System.out.println("6: Remove Flight");
                            System.out.println("7: Add Airline");
                            System.out.println("8: Remove Airline");
                            System.out.println("9: View Bookings");
                            System.out.println("10: Show Passenger Info");
                            System.out.println("11: Logout");
                            while(!validInput){
                                try{
                                    System.out.println("Enter choice: ");
                                    adminchoice=scanner.nextInt();
                                    scanner.nextLine();
                                    if(adminchoice > 11 && adminchoice < 1){
                                        validInput = false;
                                    }else{
                                        validInput = true;
                                    }
                                } catch (InputMismatchException e) {
                                    System.out.println("Invalid input! That's not an integer.");
                                    scanner.next();
                                }
                            }
                            validInput=false;
                            switch (adminchoice){
                                case 1:
                                    admin.add_airport(airports);
                                    break;
                                case 2:
                                    admin.remove_airport(flights,airports);
                                    break;
                                case 3:
                                    admin.display_airport_info(airports);
                                    break;
                                case 4:
                                    admin.add_flights(flights,airports,Airlines);
                                    break;
                                case 5:
                                    admin.display_flights(flights);
                                    break;
                                case 6:
                                    admin.delete_flight(flights);
                                    break;
                                case 7:
                                    admin.add_airline(Airlines);
                                    break;
                                case 8:
                                    admin.remove_airline(flights,Airlines);
                                    break;
                                case 9:
                                    admin.display_bookings(bookings);
                                    break;
                                case 10:
                                    admin.search_passenger(passengers);
                                    break;
                                case 11:
                                    adminmain=false;
                                    break;
                                default:
                                    break;
                            }
                        }
                    }else{
                        System.out.println("Login failed. Please try again.");
                    }
                    break;
                case 2:
                    logmain=true;
                    System.out.println("Enter choice: ");
                    System.out.println("1: Log in\n2: Sign up");
                    while(!validInput){
                        try{
                            System.out.println("Enter choice: ");
                            logchoice=scanner.nextInt();
                            scanner.nextLine();
                            if(logchoice > 2 && logchoice < 1){
                                validInput = false;
                            }else{
                                validInput = true;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! That's not an integer.");
                            scanner.next();
                        }
                    }
                    validInput=false;
                    while (logmain){
                        switch (logchoice){
                            case 1:
                                passenger=usermanager.passenger_log_in(passengers);
                                logmain=false;
                                break;
                            case 2:
                                passenger=usermanager.passenger_signup(passengers);
                                if(passenger!=null){
                                    passengers.add(passenger);
                                }
                                logmain=false;
                                break;
                            default:
                                break;
                        }
                    }
                    if(passenger!=null){
                        System.out.println("Welcome "+passenger.name);
                        passengermain=true;
                        while (passengermain){
                            System.out.println("Enter choice:");
                            System.out.println("1: Display Flight Plane");
                            System.out.println("2: Search Flights");
                            System.out.println("3: Book Flight");
                            System.out.println("4: View Bookings");
                            System.out.println("5: Cancel Booking");
                            System.out.println("6: Logout");
                            while(!validInput){
                                try{
                                    System.out.println("Enter choice: ");
                                    passchoice=scanner.nextInt();
                                    scanner.nextLine();
                                    if(passchoice > 6 && passchoice < 1){
                                        validInput = false;
                                    }else{
                                        validInput = true;
                                    }
                                } catch (InputMismatchException e) {
                                    System.out.println("Invalid input! That's not an integer.");
                                    scanner.next();
                                }
                            }
                            validInput=false;
                            switch (passchoice){
                                case 1:
                                    passenger.display_flight_plane(flights);
                                    break;
                                case 2:
                                    passenger.search_flight(flights);
                                    break;
                                case 3:
                                    passenger.book_flight(flights,bookings);
                                    break;
                                case 4:
                                    passenger.show_bookings(bookings);
                                    break;
                                case 5:
                                    passenger.delete_booking(flights,bookings);
                                    break;
                                case 6:
                                    passengermain=false;
                                    break;
                                default:
                                    break;
                            }
                        }
                    }else{
                        System.out.println("Login failed. Please try again.");
                    }
                    break;
                case 3:
                    Filehandler.saveadmins(filename,admins);
                    Filehandler.saveairlines(Airlinefile,Airlines);
                    Filehandler.savepassengers(passengerfile,passengers);
                    Filehandler.saveairports(airportfile,airports);
                    Filehandler.saveFlights(flightfile,flights);
                    Filehandler.saveBookings(bookingfile,bookings);
                    main=false;
                    break;
                default:
                    break;
            }
        }
    }
}