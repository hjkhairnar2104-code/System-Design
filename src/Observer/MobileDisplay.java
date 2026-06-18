package Observer;

public class MobileDisplay implements Observer {

    public void update(int temperature) {

        System.out.println(
                "Mobile Temperature: "
                        + temperature
        );
    }
}