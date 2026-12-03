package org.example;

import java.util.Scanner;
import java.util.function.Consumer;

public class UserInterface {
    private static final String[] Meats = {"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"};
    private static final String[] Cheeses = {"Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Feta"};
    private static final String[] Others = {"Onions", "Mushrooms", "Bell Peppers", "Olives",
            "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"};
    private static final String[] Flavors = {"Cola", "Diet Cola", "Lemon-Lime", "Root Beer",
            "Orange Soda", "Iced Tea"};

    private final Scanner Input = new Scanner(System.in);
    private final ReceiptManager Receipts = new ReceiptManager();
    private Order CurrentOrder;
    private boolean Running;

    public void Start() {
        Running = true;
        while (Running) {
            HomeScreen();
        }
        System.out.println("\nThanks for visiting PIZZA-licious. Goodbye!");
    }

    // ---------------- Home Screen ----------------
    private void HomeScreen() {
        System.out.println("\n========== PIZZA-licious ==========");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        int Choice = ReadInt("Choose an option: ", 0, 1);

        if (Choice == 1) {
            CurrentOrder = new Order();
            OrderScreen();
        } else {
            Running = false;
        }
    }

    // ---------------- Order Screen ----------------
    private void OrderScreen() {
        boolean Ordering = true;
        while (Ordering) {
            System.out.println("\n---------- Your Order ----------");
            if (CurrentOrder.GetItems().isEmpty()) {
                System.out.println("(nothing added yet)");
            } else {
                int Number = 1;
                for (OrderItem Item : CurrentOrder.GetItems()) {
                    String FirstLine = Item.GetDescription().split("\n")[0];
                    System.out.printf("%d) %-50s $%6.2f%n", Number++, FirstLine, Item.GetPrice());
                }
            }

            System.out.println("\n1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            int Choice = ReadInt("Choose an option: ", 0, 4);

            switch (Choice) {
                case 1:
                    AddPizzaScreen();
                    break;
                case 2:
                    AddDrinkScreen();
                    break;
                case 3:
                    AddGarlicKnotsScreen();
                    break;
                case 4:
                    Ordering = !CheckoutScreen();
                    break;
                default:
                    System.out.println("Order canceled.");
                    CurrentOrder = null;
                    Ordering = false;
            }
        }
    }

    // ---------------- Add Pizza ----------------
    private void AddPizzaScreen() {
        System.out.println("\n---------- Add Pizza ----------");
        CrustType Crust = ChooseOne("Select your crust:", CrustType.values());
        PizzaSize Size = ChooseOne("Pizza size:", PizzaSize.values());
        Pizza NewPizza = new Pizza(Size, Crust);

        System.out.println("\nToppings (you can add extras of each topping)");
        AddToppings(NewPizza, "Meat:", Meats, PremiumCategory.Meat);
        AddToppings(NewPizza, "Cheese:", Cheeses, PremiumCategory.Cheese);
        AddToppings(NewPizza, "Other toppings:", Others, null);

        PickMany("Select sauces:", Sauce.values(), NewPizza::AddSauce);
        PickMany("Sides:", Side.values(), NewPizza::AddSide);

        NewPizza.SetStuffedCrust(ReadYesNo("\nWould you like the pizza with stuffed crust? (y/n): "));

        CurrentOrder.AddItem(NewPizza);
        System.out.println("Pizza added to your order!");
    }

    // Category == null means regular (free) toppings
    private void AddToppings(Pizza ToppedPizza, String Heading, String[] Names, PremiumCategory Category) {
        while (true) {
            System.out.println("\n" + Heading);
            for (int I = 0; I < Names.length; I++) {
                System.out.println((I + 1) + ") " + Names[I]);
            }
            System.out.println("0) Done");

            int Choice = ReadInt("Add a topping: ", 0, Names.length);
            if (Choice == 0) {
                return;
            }

            String Name = Names[Choice - 1];
            if (AlreadyHas(ToppedPizza, Name)) {
                System.out.println(Name + " is already on the pizza. Say yes to extra when you add it.");
                continue;
            }

            Topping NewTopping;
            if (Category == null) {
                NewTopping = new RegularTopping(Name);
            } else {
                NewTopping = new PremiumTopping(Name, Category);
            }
            NewTopping.SetExtra(ReadYesNo("Extra " + Name + "? (y/n): "));
            ToppedPizza.AddTopping(NewTopping);
            System.out.println("Added " + NewTopping);
        }
    }

    private boolean AlreadyHas(Pizza ToppedPizza, String Name) {
        for (Topping Existing : ToppedPizza.GetToppings()) {
            if (Existing.GetName().equals(Name)) {
                return true;
            }
        }
        return false;
    }

    // ---------------- Add Drink ----------------
    private void AddDrinkScreen() {
        System.out.println("\n---------- Add Drink ----------");
        DrinkSize Size = ChooseOne("Select drink size:", DrinkSize.values());
        String Flavor = ChooseOne("Select flavor:", Flavors);

        CurrentOrder.AddItem(new Drink(Size, Flavor));
        System.out.println("Drink added to your order!");
    }

    // ---------------- Add Garlic Knots ----------------
    private void AddGarlicKnotsScreen() {
        System.out.println("\n---------- Add Garlic Knots ----------");
        int Quantity = ReadInt("How many orders of garlic knots? (1-10): ", 1, 10);

        CurrentOrder.AddItem(new GarlicKnots(Quantity));
        System.out.println("Garlic knots added to your order!");
    }

    // ---------------- Checkout ----------------
    // Returns true when the order is finished (confirmed or canceled)
    private boolean CheckoutScreen() {
        if (!CurrentOrder.HasRequiredItems()) {
            System.out.println("\nYour order is empty. Add a pizza, drink or garlic knots first.");
            return false;
        }

        CurrentOrder.SetCustomerName(ReadName("\nName for the order: "));

        System.out.println("\n" + CurrentOrder.GetOrderDetails());
        System.out.println("1) Confirm");
        System.out.println("0) Cancel");
        int Choice = ReadInt("Choose an option: ", 0, 1);

        if (Choice == 1) {
            Receipts.SaveReceipt(CurrentOrder);
        } else {
            System.out.println("Order canceled.");
        }
        CurrentOrder = null;
        return true;
    }

    // ---------------- Input helpers ----------------
    private <T> T ChooseOne(String Title, T[] Options) {
        System.out.println("\n" + Title);
        for (int I = 0; I < Options.length; I++) {
            System.out.println((I + 1) + ") " + Options[I]);
        }
        int Choice = ReadInt("Choose: ", 1, Options.length);
        return Options[Choice - 1];
    }

    private <T> void PickMany(String Heading, T[] Options, Consumer<T> Adder) {
        while (true) {
            System.out.println("\n" + Heading);
            for (int I = 0; I < Options.length; I++) {
                System.out.println((I + 1) + ") " + Options[I]);
            }
            System.out.println("0) Done");

            int Choice = ReadInt("Choose: ", 0, Options.length);
            if (Choice == 0) {
                return;
            }
            Adder.accept(Options[Choice - 1]);
            System.out.println("Added " + Options[Choice - 1]);
        }
    }

    private int ReadInt(String Prompt, int Min, int Max) {
        while (true) {
            System.out.print(Prompt);
            String Line = Input.nextLine().trim();
            try {
                int Value = Integer.parseInt(Line);
                if (Value >= Min && Value <= Max) {
                    return Value;
                }
            } catch (NumberFormatException Ex) {
                // fall through to the message below
            }
            System.out.println("Please enter a number from " + Min + " to " + Max + ".");
        }
    }

    private String ReadName(String Prompt) {
        while (true) {
            System.out.print(Prompt);
            String Line = Input.nextLine().trim();
            if (!Line.isEmpty()) {
                return Line;
            }
            System.out.println("Please enter a name for the order.");
        }
    }

    private boolean ReadYesNo(String Prompt) {
        while (true) {
            System.out.print(Prompt);
            String Line = Input.nextLine().trim().toLowerCase();
            if (Line.equals("y") || Line.equals("yes")) {
                return true;
            }
            if (Line.equals("n") || Line.equals("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }
}
