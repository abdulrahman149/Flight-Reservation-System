public class payment {
    int payment_id;
    double payment_amount;
    String method;
    static int counter=1;

    public payment(String method,double payment_amount){
        this.payment_amount=payment_amount;
        this.method=method;
        configure_id();
    }

    private void configure_id(){
        this.payment_id=counter;
        counter++;
    }


}
