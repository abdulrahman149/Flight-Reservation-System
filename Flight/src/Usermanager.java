import java.util.*;

public class Usermanager {
    public String name,username,password, mobile_number;
    Scanner scanner=new Scanner(System.in);

    public Admin admin_signup(List<Admin> admins){
        System.out.println("Enter your name: ");
        name= scanner.nextLine();
        boolean validemail=false;
        while(!validemail){
            System.out.println("Enter your Email:");
            username=scanner.nextLine();
            if(username.contains("@")){
                validemail=true;
            }
            else{
                System.out.println("Invalid email");
            }
        }
        for (Admin admin:admins){
            if(admin.getusername().equals(username)){
                System.out.println("Email already exists. Please enter a new one");
                return null;
            }
        }
        do {
            System.out.println("Create your password:");
            String temppassword = scanner.nextLine();
            System.out.println("Re-enter your password:");
            password = scanner.nextLine();
            if (temppassword.equals(password)) {
                break;
            }
            System.out.println("Passwords do not match. Please try again.");
        } while (true);

        return new Admin(name,username,password);
    }

    public Passenger passenger_signup(List<Passenger> passengers){
        System.out.println("Enter your name: ");
        name= scanner.nextLine();
        System.out.println("Enter your Phone number: ");
        mobile_number=scanner.nextLine();
        boolean validemail=false;
        while(!validemail){
            System.out.println("Enter your Email:");
            username=scanner.nextLine();
            if(username.contains("@")){
                validemail=true;
            }
            else{
                System.out.println("Invalid email");
            }
        }
        for (Passenger passenger:passengers){
            if(passenger.getusername().equals(username)){
                System.out.println("Email already exists. Please enter a new one");
                return null;
            }
        }
        do {
            System.out.println("Create your password:");
            String temppassword = scanner.nextLine();
            System.out.println("Re-enter your password:");
            password = scanner.nextLine();
            if (temppassword.equals(password)) {
                break;
            }
            System.out.println("Passwords do not match. Please try again.");
        } while (true);
        return new Passenger(name,username,password,mobile_number);
    }

    public Admin admin_log_in(List<Admin> admins){
        System.out.println("Enter your Email:");
        username=scanner.nextLine();
        System.out.println("Enter password: ");
        password=scanner.nextLine();
        for(Admin admin:admins){
            if(admin.getusername().equals(username)&& admin.getpassword().equals(password)){
                return admin;
            }
        }
        System.out.println("Admin not found");
        return null;
    }

    public Passenger passenger_log_in(List<Passenger> passengers){
        System.out.println("Enter your Email:");
        username=scanner.nextLine();
        System.out.println("Enter password: ");
        password=scanner.nextLine();
        for(Passenger passenger:passengers){
            if(passenger.getusername().equals(username)&&passenger.getpassword().equals(password)){
                return passenger;
            }
        }
        System.out.println("Passenger not found");
        return null;
    }

}
