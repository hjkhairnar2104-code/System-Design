package StructuralDesignatterns;

interface PaymentGateway{
    void pay(String orderId,int amount);
}

class Gpaygateway implements PaymentGateway{
    @Override
    public void pay(String orderId,int amount) {
        System.out.println("Order id is"+orderId+"Order Amount is"+amount);
    }
}
class RazorpayAdapter implements PaymentGateway{
    private RazorpayApi razorpayApi;
    public RazorpayAdapter(){
        this.razorpayApi=new RazorpayApi();
    }

    @Override
    public void pay(String orderId, int amount) {
        razorpayApi.makePayment(orderId,amount);
    }
}

class RazorpayApi{
    public void makePayment(String orderId,int amount) {
        System.out.println("Order id is"+orderId+"Order Amount is"+amount);
    }
}

class PaymentService{
    public PaymentGateway paymentGateway;
    PaymentService(PaymentGateway paymentGateway){
        this.paymentGateway=paymentGateway;
    }
    public void checkout(String orderId,int amount){
        paymentGateway.pay(orderId,amount);
    }
}



public class AdapterDesignPattern {
    public static void main(String[] args){

         PaymentService paymentService=new PaymentService(new RazorpayAdapter());
         paymentService.checkout("12",173);



    }

}
