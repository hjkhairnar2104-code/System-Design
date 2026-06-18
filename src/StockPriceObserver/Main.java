package StockPriceObserver;

public class Main {
    public static void main(String[] args) {
        StockPriceLogic s = new StockPriceLogic();

        Observer a = new MobileInvestors();
        Observer b = new WebInvestors();
        s.addUser(a);
        s.setPrice(300);


    }
}
