public class CoffeeFactory {
    public static Coffee getCoffee(int choice) {
        switch (choice) {
            case 1: return new Espresso();
            case 2: return new Latte();
            case 3: return new Cappuccino();
            case 4: return new Americano();
            case 5: return new Mocha();
            default: return null;
        }
    }
}

