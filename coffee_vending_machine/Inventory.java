import java.util.HashMap;

public class Inventory {
    private HashMap<String, Integer> stock = new HashMap<>();

    public Inventory() {
        stock.put("Espresso", 5);
        stock.put("Latte", 5);
        stock.put("Cappuccino", 5);
        stock.put("Americano", 5);
        stock.put("Mocha", 5);
    }

    public boolean available(String coffee) {
        return stock.get(coffee) > 0;
    }

    public void reduce(String coffee) {
        stock.put(coffee, stock.get(coffee) - 1);
    }
}

