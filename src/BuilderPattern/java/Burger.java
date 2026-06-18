package BuilderPattern.java;
import java.util.*;

class BurgerMeal{
    //required
    private final String bunType;
    private final String patty;

    //optional
    private final boolean hasCheese;
    private final List<String> toppings;
    private final String Side;

    private BurgerMeal(BurgerBuilder builder){
        this.bunType = builder.bunType;
        this.patty = builder.patty;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.Side = builder.Side;
    }
    @Override
    public String toString() {
        return "BurgerMeal{" +
                "bunType='" + bunType + '\'' +
                ", patty='" + patty + '\'' +
                ", hasCheese=" + hasCheese +
                ", toppings=" + toppings +
                ", Side='" + Side + '\'' +
                '}';
    }

    public static class BurgerBuilder{
        //required
        private final String bunType;
        private final String patty;

        //optional
        private  boolean hasCheese;
        private  List<String> toppings;
        private  String Side;

        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }

        public BurgerBuilder withCheese(boolean hasCheese){
            this.hasCheese=hasCheese;
            return this;
        }
        public BurgerBuilder withSide(String Side){
            this.Side=Side;
            return this;
        }

        public BurgerBuilder withToppings(List<String>toppings){
            this.toppings=toppings;
            return this;
        }
        public BurgerMeal build(){
            return new BurgerMeal(this);
        }
    }


}


public class Burger {
    public static void main(String[] args){
        BurgerMeal meal = new BurgerMeal.BurgerBuilder("Sesame Bun", "Chicken Patty")
                .withCheese(true)
                .withToppings(Arrays.asList("Onion", "Tomato"))
                .withSide("French Fries")
                .build();

        System.out.println(meal);
    }
}
