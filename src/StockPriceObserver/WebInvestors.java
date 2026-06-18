package StockPriceObserver;

public class WebInvestors implements Observer{
    @Override
    public void update(int price) {
        System.out.println("Price for mobile is updated to"+price);
    }
}
