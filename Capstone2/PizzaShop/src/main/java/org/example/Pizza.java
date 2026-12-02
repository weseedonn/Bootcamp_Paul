package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements OrderItem {
    // The requirements don't give a price for stuffed crust.
    // Ask your instructor, then change this number.
    private static final double StuffedCrustPrice = 0.00;

    private final PizzaSize Size;
    private final CrustType Crust;
    private boolean StuffedCrust;
    private final List<Topping> Toppings = new ArrayList<>();
    private final List<Sauce> Sauces = new ArrayList<>();
    private final List<Side> Sides = new ArrayList<>();

    public Pizza(PizzaSize Size, CrustType Crust) {
        this.Size = Size;
        this.Crust = Crust;
    }

    public PizzaSize GetSize() {
        return Size;
    }

    public CrustType GetCrust() {
        return Crust;
    }

    public boolean IsStuffedCrust() {
        return StuffedCrust;
    }

    public void SetStuffedCrust(boolean StuffedCrust) {
        this.StuffedCrust = StuffedCrust;
    }

    public void AddTopping(Topping NewTopping) {
        Toppings.add(NewTopping);
    }

    public void AddSauce(Sauce NewSauce) {
        if (!Sauces.contains(NewSauce)) {
            Sauces.add(NewSauce);
        }
    }

    public void AddSide(Side NewSide) {
        if (!Sides.contains(NewSide)) {
            Sides.add(NewSide);
        }
    }

    public List<Topping> GetToppings() {
        return Toppings;
    }

    public double GetBasePrice() {
        switch (Size) {
            case Personal:
                return 8.50;
            case Medium:
                return 12.00;
            default:
                return 16.50;
        }
    }

    @Override
    public double GetPrice() {
        double Total = GetBasePrice();
        if (StuffedCrust) {
            Total += StuffedCrustPrice;
        }
        for (Topping Item : Toppings) {
            Total += Item.GetPrice(Size);
        }
        return Total;
    }

    @Override
    public String GetDescription() {
        StringBuilder Text = new StringBuilder();
        Text.append(Size).append(" ").append(Crust).append(" crust pizza");
        if (StuffedCrust) {
            Text.append(" (stuffed crust)");
        }
        if (!Toppings.isEmpty()) {
            Text.append("\nToppings: ").append(Join(Toppings));
        }
        if (!Sauces.isEmpty()) {
            Text.append("\nSauces: ").append(Join(Sauces));
        }
        if (!Sides.isEmpty()) {
            Text.append("\nSides: ").append(Join(Sides));
        }
        return Text.toString();
    }

    private static String Join(List<?> Items) {
        StringBuilder Text = new StringBuilder();
        for (int I = 0; I < Items.size(); I++) {
            if (I > 0) {
                Text.append(", ");
            }
            Text.append(Items.get(I));
        }
        return Text.toString();
    }
}
