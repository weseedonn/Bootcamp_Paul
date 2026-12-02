package org.example;

public class GarlicKnots implements OrderItem {
    private static final double Price = 1.50;

    private final int Quantity;

    public GarlicKnots(int Quantity) {
        this.Quantity = Quantity;
    }

    public int GetQuantity() {
        return Quantity;
    }

    @Override
    public double GetPrice() {
        return Price * Quantity;
    }

    @Override
    public String GetDescription() {
        return "Garlic Knots x" + Quantity;
    }
}
