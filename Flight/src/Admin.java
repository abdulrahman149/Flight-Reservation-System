import java.util.*;
import java.text.*;

public class Admin extends User {
    Scanner scanner=new Scanner(System.in);
    public Admin(String name, String username, String password){
        super(name,username,password);
    }
    public void add_airport(List<Airport> airports){
        String airname,airlocation,aircode;
        System.out.println("Please enter Airport details:");
        boolean check=true;
        boolean found=false;
        do{
            System.out.print("Airport name: ");
            airname=scanner.nextLine();
            for(Airport airport:airports){
                if(airport.name.equalsIgnoreCase(airname)){
                    found=true;
                    break;
                }
            }
            if(found){
                System.out.println("Airport already exists");
                check=true;
            }
            else
                check=false;
        }while(check);
        System.out.print("Airport Location: ");
        airlocation=scanner.nextLine();
        System.out.print("Airport code: ");
        aircode= scanner.nextLine();
        Airport airport=new Airport(airname,airlocation,aircode);
        airports.add(airport);
        System.out.println("Airport added successfully!!");
    }

    public void remove_airport(List<Flight> flights,List<Airport> airports) {
        Scanner scanner = new Scanner(System.in);
        String aircode;
        if (airports.isEmpty()) {
            System.out.println("No Airports to delete.");
        } else {
            System.out.print("Enter Airport code to delete: ");
            aircode = scanner.nextLine();
            for(Flight flight:flights){
                if(flight.arrival_airport.code.equalsIgnoreCase(aircode)||flight.departure_airport.name.equalsIgnoreCase(aircode)){
                    System.out.println("Can't delete airport because it has flights registered to it");
                    return;
                }
            }
            boolean found = false;
            Iterator<Airport> iterator = airports.iterator();
            while (iterator.hasNext()) {
                Airport airport = iterator.next();
                if (aircode.equals(airport.code)) {
                    iterator.remove();
                    found = true;
                    System.out.println("Airport with code " + aircode + " has been removed.");
                    break;
                }
            }
            if (!found) {
                System.out.println("Airport code not found.");
            }
        }
    }

    public void display_airport_info(List<Airport> airports) {
        if (airports.isEmpty()) {
            System.out.println("No Airports to display");
        } else {
            String rowSeparator = "+-------------------------------+----------------------+----------------------+";
            System.out.println(rowSeparator);
            System.out.printf("| %-30s | %-20s | %-20s |%n", "Airport Name", "Location", "Code");
            System.out.println(rowSeparator);
            for (Airport air : airports) {
                System.out.printf("| %-30s | %-20s | %-20s |%n", air.name, air.location, air.code);
                System.out.println(rowSeparator);
            }
        }
    }

    public void display_bookings(List<Booking> bookings){
        if(bookings.isEmpty()){
            System.out.println("No Bookings to display");
            return;
        }
        else{
            for(Booking booking:bookings){
                System.out.println("Booking id: "+booking.getBooking_id());
                System.out.println("Passenger id: "+booking.passenger_id);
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
    }

    public void add_flights(List<Flight> flights, List<Airport> airports, List<Airline> airlines) {
        String flightnum;
        boolean check;

        // Loop for checking if the flight number already exists
        do {
            System.out.println("Enter Flight number: ");
            flightnum = scanner.nextLine();
            check = true; // Reset check flag

            // Check if the flight number already exists
            for (Flight flight : flights) {
                if (flight.Flight_number.equals(flightnum)) {
                    System.out.println("This flight already exists");
                    check = false; // Set to false if flight exists
                    break; // Exit the loop if a duplicate is found
                }
            }
        } while (!check); // Repeat until a unique flight number is entered

        // Get the departure and arrival dates
        String deptdate;
        String arrdate;
        deptdate = getValidDate("Enter Departure Date (dd-MM-yyyy):");
        arrdate = getValidDate("Enter Arrival Date (dd-MM-yyyy):");

        // Validate date sequence
        if (!isDateSequenceValid(deptdate, arrdate)) {
            System.out.println("Error: Arrival date must be the same as or after the departure date.");
            return;
        }

        String airdeptname;
        boolean found;
        Airport deptairport=null;

        // Check if the departure airport exists
        do {
            System.out.println("Enter Departure Airport name:");
            airdeptname = scanner.nextLine();
            found = false;

            // Check if the airport exists in the list
            for (Airport airport : airports) {
                if (airport.name.equals(airdeptname)) {
                    deptairport=airport;
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Airport doesn't exist");
            }
        } while (!found);

        Airport arrival_airport=null;
        String airarrname;
        found = false;
        do {
            System.out.println("Enter Arrival Airport name:");
            airarrname = scanner.nextLine();
            if(airarrname.equalsIgnoreCase(airdeptname)){
                System.out.println("Arrival airport can't be the same as departure airport");
                found=false;
                continue;
            }
            found = false;
            for (Airport airport : airports) {
                if (airport.name.equals(airarrname)) {
                    arrival_airport=airport;
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Airport doesn't exist");
            }
        } while (!found);
        Airline new_airline=new Airline();
        boolean found2=false;
        boolean check2=true;
        do{
            System.out.println("Enter Airline name: ");
            String airline = scanner.nextLine();
            for(Airline airline1:airlines){
                if(airline1.name.equalsIgnoreCase(airline)){
                    new_airline=airline1;
                    found2=true;
                    check2=false;
                    break;
                }
            }
            if(!found2)
                System.out.println("Airline not found");
        }while(check2);
        String airtype;
        do {
            System.out.println("Enter Airplane Type:");
            airtype = scanner.nextLine();
            if (airtype.equalsIgnoreCase("Airbus") || airtype.equalsIgnoreCase("Boeing")) {
                check = false;
            } else {
                System.out.println("Invalid Airplane Type");
                check = true;
            }
        } while (check);
        Flight flight = new Flight(flightnum, deptdate, arrdate, deptairport, arrival_airport, new_airline, airtype);
        flights.add(flight);
        System.out.println("Flight added successfully!!");
    }


    public void display_flights(List<Flight> flights){
        if(flights.isEmpty()){
            System.out.println("No flights to display");
        }
        else{
            for(Flight flight:flights){
                System.out.println("Flight number: "+flight.Flight_number);
                System.out.println("Flight Departure Date: "+flight.departure_date);
                System.out.println("Flight Arrival Date: "+flight.arrival_date);
                System.out.println("Flight Departure Airport: "+flight.departure_airport.name);
                System.out.println("Flight Arrival Airport: "+flight.arrival_airport.name);
                System.out.println("Flight Airline: "+flight.Airline.name);
                System.out.println("Flight Airplane Type: "+flight.Airplane_type);
                System.out.println("--------------------------------------------------------------------");
            }
        }
    }



    public void delete_flight(List<Flight> flights){
        System.out.println("Enter Flight number to delete: ");
        String flightnum=scanner.nextLine();
        if(flights.isEmpty()){
            System.out.println("No Flights to delete");
        }
        else{
            boolean found=false;
            Iterator<Flight> iterator=flights.iterator();
            while (iterator.hasNext()){
                Flight flight=iterator.next();
                if(flightnum.equals(flight.Flight_number)){
                    iterator.remove();
                    found=true;
                    System.out.println("Flight "+flightnum+" has been removed");
                    break;
                }
            }
            if(!found)
                System.out.println("Flight not found");
        }
    }

    public void add_airline(List<Airline> airline){
        boolean check=true;
        boolean validInput=false;
        boolean found=false;
        String airline_name;
        do{
            System.out.println("Enter Airline Name: ");
            airline_name=scanner.nextLine();
            for(Airline airline1:airline){
                if(airline1.name.equalsIgnoreCase(airline_name)){
                    found=true;
                    break;
                }
            }
            if (found){
                System.out.println("Airline already exists");
                check=true;
            }
            else
                check=false;
        }while(check);
        System.out.println("Enter First-Class ticket price:");
        int first=0;
        while(!validInput){
            try{
                first=scanner.nextInt();
                scanner.nextLine();
                validInput=true;
            }catch (InputMismatchException e) {
                System.out.println("Invalid input! That's not an integer.");
                scanner.next();
            }
        }
        validInput=false;
        int business=0;
        System.out.println("Enter Business-Class ticket price:");
        while(!validInput){
            try{
                business=scanner.nextInt();
                scanner.nextLine();
                validInput=true;
            }catch (InputMismatchException e) {
                System.out.println("Invalid input! That's not an integer.");
                scanner.next();
            }
        }
        validInput=false;
        int economy=0;
        System.out.println("Enter Economy-Class ticket price:");
        while(!validInput){
            try{
                economy=scanner.nextInt();
                scanner.nextLine();
                validInput=true;
            }catch (InputMismatchException e) {
                System.out.println("Invalid input! That's not an integer.");
                scanner.next();
            }
        }
        validInput=false;
        Airline new_airline=new Airline(airline_name,first,business,economy);
        airline.add(new_airline);
        System.out.println("Airline added successfully!!");
    }

    public void remove_airline(List<Flight> flights,List<Airline> airline){
        System.out.println("Enter Airline name to delete: ");
        String airline_name= scanner.nextLine();
        for(Flight flight:flights){
            if(flight.Airline.name.equalsIgnoreCase(airline_name)){
                System.out.println("Can't delete Airline because it has flights registered to it");
                return;
            }
        }
        if(airline.isEmpty())
            System.out.println("No Airline to delete");
        else{
            boolean found=false;
            Iterator<Airline> iterator= airline.iterator();
            while (iterator.hasNext()){
                Airline airline1=iterator.next();
                if(airline_name.equals(airline1.name)){
                    iterator.remove();
                    found=true;
                    System.out.println("Airline "+airline_name+" has been removed");
                    break;
                }
            }
            if(!found)
                System.out.println("Airline not found");
        }

    }

    public void search_passenger(List<Passenger> passengers){
        boolean found=false;
        System.out.println("Enter Passenger's ID: ");
        int passid=scanner.nextInt();
        scanner.nextLine();
        for(Passenger passenger:passengers){
            if(passenger.getId()==passid){
                System.out.println("Passenger's name: "+passenger.name);
                System.out.println("Passenger's mobile number: "+passenger.mobile_number);
                System.out.println("Passenger's E-mail: "+passenger.getusername());
                found=true;
            }
        }
        if(!found){
            System.out.println("Passenger not found");
        }
    }

    public void setPassword(String password) {
        super.setPassword(password);
    }

    public void setUsername(String username) {
        super.setUsername(username);
    }

    public String getusername(){
        return super.username;
    }

    public String getpassword(){
        return super.password;
    }

    private String getValidDate(String prompt) {
        String date;
        while (true) {
            System.out.println(prompt);
            date = scanner.nextLine();
            if (isValidDateFormat(date)) break;
            System.out.println("Invalid date format. Please enter the date in dd-MM-yyyy format.");
        }
        return date;
    }

    private boolean isValidDateFormat(String date) {
        try {
            new SimpleDateFormat("dd-MM-yyyy").parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    private boolean isDateSequenceValid(String deptDate, String arrDate) {
        try {
            SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
            Date departure = format.parse(deptDate);
            Date arrival = format.parse(arrDate);
            return !arrival.before(departure);
        } catch (ParseException e) {
            return false;
        }
    }

}
