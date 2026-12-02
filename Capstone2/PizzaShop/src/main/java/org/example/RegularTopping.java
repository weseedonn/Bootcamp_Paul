package org.example;

public class RegularTopping extends Topping {

    public RegularTopping(String Name) {
        super(Name);
    }

    @Override
    public double GetPrice(PizzaSize Size) {
        return 0.0; // regular toppings are included, even extras
    }
}
