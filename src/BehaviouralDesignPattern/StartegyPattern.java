package BehaviouralDesignPattern;


interface Payment{
    void pay(int amount);
}

class CrytoPayment implements Payment{
    @Override
    public void pay(int amount) {
        System.out.println("Amount paid by crypto is"+amount);
    }
}
class UpiPayment implements Payment{

    @Override
    public void pay(int amount) {
        System.out.println("Payment done by g pay");
    }
}

class ShopingCart{
    private Payment payment;
    public void setPayment(Payment payment){
        this.payment=payment;
    }
    public void checkout(int amount){
        payment.pay(amount);
    }

}

public class StartegyPattern {
    public static void main(String[] args){
        ShopingCart shopingCart=new ShopingCart();
        shopingCart.setPayment(new CrytoPayment());
        shopingCart.checkout(1000);

    }
}
