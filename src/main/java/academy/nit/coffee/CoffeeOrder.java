package academy.nit.coffee;

public class CoffeeOrder {

    public static int unitPriceCents(String drink) {

        if (drink == null) {
            throw new IllegalArgumentException("Drink is required");
        }

        switch (drink) {
            case "Latte":
                return 450;
            case "Cappuccino":
                return 475;
            case "Espresso":
                return 300;
            case "Mocha":
                return 525;
            default:
                throw new IllegalArgumentException("Unknown drink");
        }
    }

    public static int totalCents(String drink, int quantity) {

        if (quantity < 1 || quantity > 20) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        return Math.multiplyExact(unitPriceCents(drink), quantity);
    }
}
