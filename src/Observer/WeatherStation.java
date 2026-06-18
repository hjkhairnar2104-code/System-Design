package Observer;


import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {

    List<Observer> observers =
            new ArrayList<>();

    int temperature;

    public void subscribe(Observer observer) {

        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {

        observers.remove(observer);
    }

    public void notifyObservers() {

        for(Observer observer : observers) {

            observer.update(temperature);
        }
    }

    void setTemperature(int temperature) {

        this.temperature = temperature;

        notifyObservers();
    }
}