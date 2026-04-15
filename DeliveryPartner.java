class DeliveryPartner extends PremiumCustomer {
String vehicleType;String Deliveryorder;


public DeliveryPartner(String vehicleType,String Deliveryorder){
    super(0.25,7000.0);
    this.vehicleType=vehicleType;
    this.Deliveryorder=Deliveryorder;
}
public void addDeliveryOrder(){
     System.out.println("User Account Created Successfully");
    System.out.println("USER ID: " +userId + " NAME: " +name);
    System.out.println("Customer Address: "+address);
    System.out.println("Finall bill after Discount: "+bill*discount);
    System.out.println("Order delivered using  "+vehicleType);
    System.out.println("Delivery order: "+Deliveryorder);
    System.out.println("New user added successfully");
    System.out.println("THANKYOU");

}
    public static void main(String[] args){
    DeliveryPartner d=new DeliveryPartner("BIKE","FOOD");
    d.addDeliveryOrder();
}}