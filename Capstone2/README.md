# PIZZA-licious POS (Capstone 2)

A command-line point-of-sale app for PIZZA-licious, a custom pizza shop. A customer builds an order with custom pizzas, drinks and garlic knots, enters a name for the order, reviews the total, and the app saves a receipt file for every completed order.

## Features
- Home screen with New Order and Exit; the app keeps running until you exit
- Custom pizzas: 3 sizes, 4 crust types, regular and premium toppings (with extras), sauces, sides and stuffed crust
- Drinks in 3 sizes and several flavors, plus garlic knots
- An order with 0 pizzas must include a drink or garlic knots
- Checkout asks for a name for the order, then lists every item with its toppings and the total
- Receipts saved to `receipts/yyyyMMdd-HHmmss.txt`

## How to run
1. Clone the repo and open the `PizzaShop` folder (inside `Capstone2`) in IntelliJ IDEA (JDK 17 or newer).
2. Run `Main` (`PizzaShop/src/main/java/org/example/Main.java`).
3. Follow the menus in the console.

## Class diagram
![UML class diagram](docs/PIZZA-SHOP-UML.png)
