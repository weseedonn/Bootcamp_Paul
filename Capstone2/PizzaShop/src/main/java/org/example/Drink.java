package org.example;

public class Drink implements OrderItem {
    private final DrinkSize Size;
    private final String Flavor;

    public Drink(DrinkSize Size, String Flavor) {
        this.Size = Size;
        this.Flavor = Flavor;
    }

    public DrinkSize GetSize() {
        return Size;
    }

    public String GetFlavor() {
        return Flavor;
    }

    @Override
    public double GetPrice() {
        switch (Size) {
            case Small:
                return 2.00;
            case Medium:
                return 2.50;
            default:
                return 3.00;
        }
    }

    @Override
    public String GetDescription() {
        return Size + " " + Flavor + " drink";
    }
}
