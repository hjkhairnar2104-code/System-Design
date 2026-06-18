package StockPriceObserver;

public class MobileInvestors implements Observer{
    @Override
    public void update(int price) {
        System.out.println("Price for mobile is updated to"+price);
    }

}
