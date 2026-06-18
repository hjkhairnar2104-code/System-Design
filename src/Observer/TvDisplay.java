package Observer;

public class TvDisplay implements Observer {

    public void update(int temperature) {

        System.out.println(
                "TV Temperature: "
                        + temperature
        );
    }
}