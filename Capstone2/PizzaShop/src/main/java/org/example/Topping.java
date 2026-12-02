package org.example;

public abstract class Topping {
    private final String Name;
    private boolean Extra;

    public Topping(String Name) {
        this.Name = Name;
    }

    public String GetName() {
        return Name;
    }

    public boolean IsExtra() {
        return Extra;
    }

    public void SetExtra(boolean Extra) {
        this.Extra = Extra;
    }

    public abstract double GetPrice(PizzaSize Size);

    @Override
    public String toString() {
        return Extra ? Name + " (extra)" : Name;
    }
}
