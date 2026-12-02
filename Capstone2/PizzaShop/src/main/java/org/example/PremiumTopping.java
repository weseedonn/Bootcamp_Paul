package org.example;

public class PremiumTopping extends Topping {
    // Prices are in this order: Personal (8"), Medium (12"), Large (16")
    private static final double[] MeatBase = {1.00, 2.00, 3.00};
    private static final double[] MeatExtra = {0.50, 1.00, 1.50};
    private static final double[] CheeseBase = {0.75, 1.50, 2.25};
    private static final double[] CheeseExtra = {0.30, 0.60, 0.90};

    private final PremiumCategory Category;

    public PremiumTopping(String Name, PremiumCategory Category) {
        super(Name);
        this.Category = Category;
    }

    public double GetBasePrice(PizzaSize Size) {
        double[] Prices = (Category == PremiumCategory.Meat) ? MeatBase : CheeseBase;
        return Prices[Size.ordinal()];
    }

    public double GetExtraPrice(PizzaSize Size) {
        double[] Prices = (Category == PremiumCategory.Meat) ? MeatExtra : CheeseExtra;
        return Prices[Size.ordinal()];
    }

    @Override
    public double GetPrice(PizzaSize Size) {
        double Price = GetBasePrice(Size);
        if (IsExtra()) {
            Price += GetExtraPrice(Size);
        }
        return Price;
    }
}
