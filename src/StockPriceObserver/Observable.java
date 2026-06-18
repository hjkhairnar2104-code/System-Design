package StockPriceObserver;

public interface Observable {
    void addUser(Observer observer);
    void removeUser(Observer observer);
    void notifyUser();
}
