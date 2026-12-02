package org.example;

public enum PizzaSize {
    Personal(8),
    Medium(12),
    Large(16);

    private final int Inches;

    PizzaSize(int Inches) {
        this.Inches = Inches;
    }

    public int GetInches() {
        return Inches;
    }

    // Shows the size with inches, like: Medium 12"
    @Override
    public String toString() {
        return name() + " " + Inches + "\"";
    }
}
