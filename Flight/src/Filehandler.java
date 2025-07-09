import java.util.*;
import java.io.*;

public class Filehandler {
    public static void saveadmins(String filename,List<Admin> admins){
        try (FileWriter writer = new FileWriter(filename)) {
            writer.append("Name,Username,Password\n");
            for(Admin admin:admins){
                writer.append(admin.name);
                writer.append(",");
                writer.append(admin.getusername());
                writer.append(",");
                writer.append(admin.getpassword());
                writer.append("\n");
            }
            System.out.println("Admin CSV created successfully");
        }
        catch (IOException e){
            System.out.println("Error while writing file: "+e.getMessage());
        }
    }

    public static void savepassengers(String filename,List<Passenger> passengers){
        try (FileWriter writer = new FileWriter(filename)) {
            writer.append("Id,Name,Username,Password,Phone number\n");
            for(Passenger passenger:passengers){
                writer.append(String.valueOf(passenger.getId()));
                writer.append(",");
                writer.append(passenger.name);
                writer.append(",");
                writer.append(passenger.username);
                writer.append(",");
                writer.append(passenger.password);
                writer.append(",");
                writer.append(passenger.mobile_number);
                writer.append("\n");
            }
            System.out.println("Passenger CSV created successfully");
        }
        catch (IOException e){
            System.out.println("Error while writing file: "+e.getMessage());
        }
    }

    public static void saveairports(String filename,List<Airport> airports){
        try (FileWriter writer = new FileWriter(filename)) {
            writer.append("Name,Location,Code\n");
            for(Airport airport:airports){
                writer.append(airport.name);
                writer.append(",");
                writer.append(airport.location);
                writer.append(",");
                writer.append(airport.code);
                writer.append("\n");
            }
            System.out.println("Airport CSV created successfully");
        }
        catch (IOException e){
            System.out.println("Error while writing file: "+e.getMessage());
        }
    }

    public static void saveairlines(String filename,List<Airline> airlines){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.append("Name,First-Class,Business-Class,Economy-Class\n");
            for (Airline airline:airlines){
                writer.append(airline.name);
                writer.append(",");
                writer.append(String.valueOf(airline.first_class_price));
                writer.append(",");
                writer.append(String.valueOf(airline.business_class_price));
                writer.append(",");
                writer.append(String.valueOf(airline.economy_class_price));
                writer.append("\n");
            }
            System.out.println("Airline CSV created successfully");
        }
        catch (IOException e){
            System.out.println("Error while writing file: "+e.getMessage());
        }
    }



    public static List<Admin> readAdmins(String filename) {
        List<Admin> admins = new ArrayList<>();
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String header = br.readLine(); // Skip header line if it exists
            if (header == null || header.trim().isEmpty()) {
                // File is empty or header is missing, return empty list
                return admins;
            }
            // Read data from CSV
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 3) {
                    String name = values[0];
                    String username = values[1];
                    String password = values[2];
                    admins.add(new Admin(name, username, password));
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
        return admins;
    }

    public static void saveFlights(String filename, List<Flight> flights) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // Write header
            writer.write("FlightNumber,DepartureDate,ArrivalDate,DepartureAirport,ArrivalAirport,AirlineName,AirplaneType,SeatStatus\n");

            for (Flight flight : flights) {
                StringBuilder seatStatusBuilder = new StringBuilder();

                // Serialize seat statuses
                for (int i = 0; i < flight.plane.plane_map.length; i++) {
                    for (int j = 0; j < flight.plane.plane_map[i].length; j++) {
                        Seat seat = flight.plane.plane_map[i][j];
                        seatStatusBuilder.append(seat.status).append("-"); // Append each seat's status
                    }
                    seatStatusBuilder.deleteCharAt(seatStatusBuilder.length() - 1); // Remove trailing dash
                    seatStatusBuilder.append("|"); // Row separator
                }
                seatStatusBuilder.deleteCharAt(seatStatusBuilder.length() - 1); // Remove trailing pipe

                // Write flight details and seat statuses
                writer.write(flight.Flight_number + "," +
                        flight.departure_date + "," +
                        flight.arrival_date + "," +
                        flight.departure_airport.code + "," +
                        flight.arrival_airport.code + "," +
                        flight.Airline.name + "," +
                        flight.Airplane_type + "," +
                        seatStatusBuilder.toString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving flights: " + e.getMessage());
        }
    }

    public static void saveBookings(String filename, List<Booking> bookings) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // Write header row
            writer.write("BookingID,FlightNumber,PassengerID,NumberOfSeats,SeatPositions,PaymentMethod,PaymentAmount");
            writer.newLine();

            for (Booking booking : bookings) {
                // Convert seat positions list to a single string (e.g., "A1-B2-C3")
                String seatPositions = String.join("-", booking.seat_position);

                // Write booking details
                writer.write(booking.getBooking_id() + "," +
                        booking.flight.Flight_number + "," +
                        booking.passenger_id + "," +
                        booking.numberOfSeats + "," +
                        seatPositions + "," +
                        booking.payment.method + "," +
                        booking.payment.payment_amount);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }





    public static List<Airport> readairports(String filename){
        List<Airport> airports=new ArrayList<>();
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String header = br.readLine(); // Skip header line if it exists
            if (header == null || header.trim().isEmpty()) {
                // File is empty or header is missing, return empty list
                return airports;
            }
            // Read data from CSV
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 3) {
                    String name = values[0];
                    String location = values[1];
                    String code = values[2];
                    airports.add(new Airport(name, location, code));
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
        return airports;
    }

    public static List<Passenger> readPassengers(String filename) {
        List<Passenger> passengers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            // Read and skip the header line
            if ((line = reader.readLine()) != null && line.startsWith("Id,")) {
                // Skipping the header
            }

            // Read each subsequent line
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String username = parts[2];
                    String password = parts[3];
                    String mobileNumber = parts[4];

                    Passenger passenger = new Passenger(name, username, password, mobileNumber);
                    passenger.setId(id);
                    passengers.add(passenger);
                }
            }

            System.out.println("Passenger data read successfully");
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing numeric values: " + e.getMessage());
        }

        return passengers;
    }

    public static List<Airline> readAirlines(String filename) {
        List<Airline> airlines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            // Read and skip the header line
            if ((line = reader.readLine()) != null && line.startsWith("Name,")) {
                // Skipping header
            }

            // Read each subsequent line
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 4) {
                    String name = parts[0];
                    int firstClassPrice = Integer.parseInt(parts[1]);
                    int businessClassPrice = Integer.parseInt(parts[2]);
                    int economyClassPrice = Integer.parseInt(parts[3]);

                    Airline airline = new Airline(name, firstClassPrice, businessClassPrice, economyClassPrice);
                    airlines.add(airline);
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing numeric values: " + e.getMessage());
        }

        return airlines;
    }

    public static List<Flight> readFlights(String filename, List<Airport> airports, List<Airline> Airlines) {
        List<Flight> flights = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine(); // Skip header row

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);
                String flightNumber = data[0];
                String departureDate = data[1];
                String arrivalDate = data[2];
                String departureAirportCode = data[3];
                String arrivalAirportCode = data[4];
                String airlineName = data[5];
                String airplaneType = data[6];
                String seatStatus = data[7];

                // Find corresponding airports and airline
                Airport departureAirport = null;
                Airport arrivalAirport = null;
                Airline airline = null;

                for (Airport airport : airports) {
                    if (airport.code.equals(departureAirportCode)) {
                        departureAirport = airport;
                    }
                    if (airport.code.equals(arrivalAirportCode)) {
                        arrivalAirport = airport;
                    }
                }

                for (Airline a : Airlines) {
                    if (a.name.equals(airlineName)) {
                        airline = a;
                    }
                }

                if (departureAirport != null && arrivalAirport != null && airline != null) {
                    Flight flight = new Flight(flightNumber, departureDate, arrivalDate, departureAirport, arrivalAirport, airline, airplaneType);

                    // Deserialize seat statuses
                    String[] rows = seatStatus.split("\\|");
                    for (int i = 0; i < rows.length; i++) {
                        String[] seats = rows[i].split("-");
                        for (int j = 0; j < seats.length; j++) {
                            char status = seats[j].charAt(0); // Get seat status
                            flight.plane.plane_map[i][j].status = status;
                        }
                    }

                    flights.add(flight);
                } else {
                    System.out.println("Error: Missing airport or airline information for flight " + flightNumber);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading flights: " + e.getMessage());
        }
        return flights;
    }

    public static List<Booking> readBookings(String filename, List<Flight> flights) {
        List<Booking> bookings = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine(); // Skip header row

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                int bookingID = Integer.parseInt(data[0]);
                String flightNumber = data[1];
                int passengerID = Integer.parseInt(data[2]);
                int numberOfSeats = Integer.parseInt(data[3]);
                String[] seatPositionsArray = data[4].split("-");
                String paymentMethod = data[5];
                double paymentAmount = Double.parseDouble(data[6]);

                // Find the associated flight
                Flight flight = flights.stream()
                        .filter(f -> f.Flight_number.equals(flightNumber))
                        .findFirst().orElse(null);

                if (flight != null) {
                    // Create a list of seat positions
                    List<String> seatPositions = new ArrayList<>();
                    for (String seatPosition : seatPositionsArray) {
                        seatPositions.add(seatPosition);

                        // Update the seat status in the flight
                        char row = seatPosition.charAt(0);
                        int column = Integer.parseInt(seatPosition.substring(1)) - 1; // Convert to 0-based index

                        int rowIndex = row - 'A'; // Convert row character to row index
                        flight.plane.plane_map[rowIndex][column].status = 'X'; // Mark as booked
                    }

                    // Create the payment object
                    payment payment = new payment(paymentMethod, paymentAmount);

                    // Create the booking object
                    Booking booking = new Booking(numberOfSeats, flight, payment, seatPositions, passengerID);
                    booking.setBooking_id(); // Ensure the booking ID is set correctly
                    bookings.add(booking);
                } else {
                    System.out.println("Error: Flight with number " + flightNumber + " not found.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading bookings: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing seat positions: " + e.getMessage());
        }

        return bookings;
    }





}
