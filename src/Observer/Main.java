package Observer;

public class Main {

    public static void main(String[] args) {

        WeatherStation station =
                new WeatherStation();

        Observer mobile =
                new MobileDisplay();

        Observer tv =
                new TvDisplay();

        station.subscribe(mobile);

        station.subscribe(tv);

        station.setTemperature(40);
    }
}