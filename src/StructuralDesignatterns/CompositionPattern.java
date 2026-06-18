package StructuralDesignatterns;

import java.util.ArrayList;
import java.util.List;

interface cartItems{
    double getPrice();
}

class Product implements  cartItems{
    String name;
    double price;
    Product(String name,double price){
        this.name=name;
        this.price=price;
    }

    @Override
    public double getPrice() {
        return price;
    }
}

class Bundle implements cartItems{
    String name;
    List<cartItems>cartItemsList=new ArrayList<>();
    Bundle(String name){
        this.name=name;
    }
    void add(cartItems cartItems){
        cartItemsList.add(cartItems);
    }
    @Override
    public double getPrice() {
        double total=0;
        for(cartItems c:cartItemsList){
            total+=c.getPrice();
        }
        return total;
    }
}

public class CompositionPattern {
    public static void main(String[] args){
        Product laptop=new Product("Dell",50000);
        Product iphone=new Product("i16",100000);
        Product cloths=new Product("Striver",10000);
        Bundle home=new Bundle("Home");
        home.add(cloths);
        home.add(laptop);
        System.out.println(home.getPrice());

    }
}
