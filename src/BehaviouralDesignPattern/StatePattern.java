package BehaviouralDesignPattern;

interface OrderState{
    void next(Order order);
}
class Order{
    private OrderState orderState;
    public Order(){
        orderState=new NewState();
    }
    public void setOrderState(OrderState orderState){
        this.orderState=orderState;
    }
    public void next(){
        orderState.next(this);
    }
}

class NewState implements OrderState{
    @Override
    public void next(Order order) {
        System.out.println("Order Paid");
        order.setOrderState(new PaidState());
    }
}
class PaidState implements OrderState{
    @Override
    public void next(Order order) {
        System.out.println("Order shipped");
        order.setOrderState(new ShippedState());
    }
}

class ShippedState implements OrderState{
    @Override
    public void next(Order order) {
        System.out.println("Order delivered");
        order.setOrderState(new DeliveredState());
    }
}
class DeliveredState implements OrderState{

    @Override
    public void next(Order order) {
        System.out.println("Already Deleivered");
    }
}

public class StatePattern {
    public static void main(String[] args) {
        Order order=new Order();
        order.next();
        order.next();
        order.next();
        order.next();
    }
}
