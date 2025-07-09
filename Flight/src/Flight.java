import java.util.*;

public class Flight {
    public String Flight_number;
    public String departure_date;
    public String arrival_date;
    public Airport departure_airport;
    public Airport arrival_airport;
    public Airline Airline;
    public String Airplane_type;
    public plane plane;

    public Flight(String Flight_number,String departure_date,String arrival_date,Airport departure_airport,Airport arrival_airport,Airline airline,String airplane_type){
        this.Flight_number=Flight_number;
        this.departure_date=departure_date;
        this.arrival_date=arrival_date;
        this.departure_airport=departure_airport;
        this.arrival_airport=arrival_airport;
        this.Airline=airline;
        this.Airplane_type=airplane_type;
        configure_plane();
    }

    public void configure_plane(){
        plane=new plane(Airplane_type,Airline.name);
    }

    public void counter(){
        int first_counter=0;
        int business_counter=0;
        int economy_counter=0;
        if(this.Airplane_type.equalsIgnoreCase("Airbus")){
            for(int i=0;i<22;i++){
                for(int j=0;j<7;j++){
                    if(i<5){
                        if(this.plane.plane_map[i][j].status=='O'){
                            first_counter++;
                            continue;
                        }
                    }
                    else if(i<12){
                        if(this.plane.plane_map[i][j].status=='O'){
                            business_counter++;
                            continue;
                        }
                    }
                    else{
                        if(this.plane.plane_map[i][j].status=='O'){
                            economy_counter++;
                            continue;
                        }
                    }
                }
            }
        }
        else{
            for(int i=0;i<25;i++){
                for(int j=0;j<10;j++){
                    if(i<5){
                        if(this.plane.plane_map[i][j].status=='O'){
                            first_counter++;
                            continue;
                        }
                    }
                    else if(i<12){
                        if(this.plane.plane_map[i][j].status=='O'){
                            business_counter++;
                            continue;
                        }
                    }
                    else{
                        if(this.plane.plane_map[i][j].status=='O'){
                            economy_counter++;
                            continue;
                        }
                    }
                }
            }
        }
        System.out.println("Available First_Class seats: "+first_counter);
        System.out.println("Available Business-Class seats: "+business_counter);
        System.out.println("Available Economy-Class seats: "+economy_counter);
    }
}
