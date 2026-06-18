package StockPriceObserver;

import java.util.ArrayList;
import java.util.List;

public class StockPriceLogic implements Observable {
    List<Observer> list=new ArrayList<>();

    int price;
    @Override
    public void addUser(Observer observer) {
        list.add(observer);
    }

    @Override
    public void removeUser(Observer observer) {
        list.remove(observer);
    }

    @Override
    public void notifyUser() {
        for(Observer o:list){
            o.update(price);
        }
    }
    public void setPrice(int p){
        price=p;
        notifyUser();
    }
}
