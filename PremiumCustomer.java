public class PremiumCustomer extends Customer {
    double discount;double bill;
    public PremiumCustomer(double discount,double bill) {
        super("ANANTAPUR, ANDHRA PRADESH");
        this.discount=discount;
        this.bill=bill;
    }
    public  calculateBill(){
        if(bill>0.50){
            System.out.println("invalid discount");
        }
        else if(bill<=0){
            System.out.println("invalid discount");
        }
        else{
            System.out.println("discount: " );
        }
    }
}