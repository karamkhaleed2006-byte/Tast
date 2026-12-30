package TrainingRoomSystem;

public class Customer {

    private int customerId;
    private String customerName;
    private int phone;

    public Customer( int customerId,String customerName,int phone){
        this.customerId =customerId;
        this.customerName = customerName;
        this.phone=phone;
    }

    public void  displayCustomer(){
        System.out.println("معرف العميل : "+customerId+"\n"
                +"اسم العميل : "+customerName+"\n"+"رقم الهاتف : "+phone);
    }

}
