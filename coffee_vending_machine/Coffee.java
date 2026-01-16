public abstract class Coffee {

    public abstract String getName();
    public abstract int basePrice();

    public void showRecipe(int coffeePct, int milkPct, String temp) {
        System.out.println("\n--- Preparation Details ---");
        System.out.println("Coffee Type : " + getName());
        System.out.println("Coffee %   : " + coffeePct + "%");
        System.out.println("Milk %     : " + milkPct + "%");
        System.out.println("Temperature: " + temp);
    }

    public void procedure() {
        System.out.println("1. Heating water");
        System.out.println("2. Brewing coffee");
        System.out.println("3. Adding milk");
        System.out.println("4. Mixing ingredients");
        System.out.println("5. Dispensing coffee ☕");
    }
}

