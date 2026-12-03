package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<OrderItem> Items = new ArrayList<>();
    private final LocalDateTime OrderDateTime = LocalDateTime.now();
    private String CustomerName = "";

    public void AddItem(OrderItem NewItem) {
        Items.add(NewItem);
    }

    public List<OrderItem> GetItems() {
        return Items;
    }

    public LocalDateTime GetOrderDateTime() {
        return OrderDateTime;
    }

    public String GetCustomerName() {
        return CustomerName;
    }

    public void SetCustomerName(String CustomerName) {
        this.CustomerName = CustomerName;
    }

    public double GetTotal() {
        double Total = 0;
        for (OrderItem Item : Items) {
            Total += Item.GetPrice();
        }
        return Total;
    }

    // An order with 0 pizzas must have a drink or garlic knots,
    // so the only invalid order is an empty one.
    public boolean HasRequiredItems() {
        return !Items.isEmpty();
    }

    public String GetOrderDetails() {
        StringBuilder Details = new StringBuilder();
        Details.append("========== PIZZA SHOP ORDER ==========\n");
        Details.append("Placed: ")
               .append(OrderDateTime.format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a")))
               .append("\n");
        if (!CustomerName.isEmpty()) {
            Details.append("Name: ").append(CustomerName).append("\n");
        }
        Details.append("\n");

        int Number = 1;
        for (OrderItem Item : Items) {
            String[] Lines = Item.GetDescription().split("\n");
            Details.append(String.format("%d) %-50s $%6.2f\n", Number++, Lines[0], Item.GetPrice()));
            for (int I = 1; I < Lines.length; I++) {
                Details.append("      ").append(Lines[I]).append("\n");
            }
        }

        Details.append("\n");
        Details.append(String.format("TOTAL: $%.2f\n", GetTotal()));
        return Details.toString();
    }
}
