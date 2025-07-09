public class Airline {
    String name;
    int first_class_price;
    int business_class_price;
    int economy_class_price;

    public Airline(String name,int first_class_price,int business_class_price,int economy_class_price){
        this.name=name;
        this.business_class_price=business_class_price;
        this.first_class_price=first_class_price;
        this.economy_class_price=economy_class_price;
    }
    public Airline(){}

}
