import java.util.*;

public class plane {
    String plane_type;
    String Airline;
    int rows, columns;
    Seat[][] plane_map;

    public plane(String plane_type, String factory){
        this.plane_type=plane_type;
        this.Airline=factory;
        configure_plane();
    }

    private void configure_plane(){
        if(plane_type.equalsIgnoreCase("Airbus")){
            this.rows=22;
            this.columns=7;
        }
        else if(plane_type.equalsIgnoreCase("Boeing")){
            this.rows=25;
            this.columns=10;
        }
        else {
            throw new IllegalArgumentException("Unknown plane type");
        }
        plane_map=new Seat[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if(i<5){
                    plane_map[i][j]=new Seat('O',"First Class");
                }
                else if(i<12){
                    plane_map[i][j]=new Seat('O',"Business Class");
                }
                else{
                    plane_map[i][j]=new Seat('O',"Economy Class");
                }
            }
        }
    }

    public void display_seat_map() {
        System.out.println("=============== Plane Map " + plane_type + " ===============");
        System.out.print("    ");
        for (int i = 1; i <= columns; i++) {
            System.out.print((i < 10 ? " " : "") + i + " ");
            // Add aisles depending on plane type
            if (plane_type.equalsIgnoreCase("Airbus") && (i == 2 || i == 5)) {
                System.out.print("   |   ");
            } else if (plane_type.equalsIgnoreCase("Boeing") && (i == 3 || i == 7)) {
                System.out.print("   |   ");
            }
        }
        System.out.println();
        for (int i = 0; i < rows; i++) {
            char rowLabel = (char) ('A' + i);
            System.out.print(rowLabel + "   ");

            for (int j = 0; j < columns; j++) {
                char displayChar = plane_map[i][j].status; // Display 'O' or 'X'

                if (plane_type.equalsIgnoreCase("Airbus") && (j == 2 || j == 5)) {
                    System.out.print("   |   ");
                } else if (plane_type.equalsIgnoreCase("Boeing") && (j == 3 || j == 7)) {
                    System.out.print("   |   ");
                }

                System.out.print(" " + displayChar + " ");
            }
            System.out.println();
        }

        System.out.println("\nLegend:\nO = Available, X = Reserved");
        System.out.println("First 5 rows are First-Class\nSecond 7 rows are Business-Class\nThe rest are Economy-Class");
    }
}
