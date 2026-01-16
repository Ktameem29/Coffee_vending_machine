import java.util.Scanner;

public class CoffeeVendingMachine {
private PaymentStrategy choosePaymentMethod() {

    System.out.println("\nSelect Payment Method:");
    System.out.println("1. Cash");
    System.out.println("2. UPI");
    System.out.println("3. Card");
    System.out.print("Choice: ");

    int choice = sc.nextInt();

    switch (choice) {
        case 1: return new CashPayment();
        case 2: return new UPIPayment();
        case 3: return new CardPayment();
        default:
            System.out.println("Invalid payment method");
            return null;
    }
}

    private Inventory inventory = new Inventory();
    private Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {
            showMenu();
            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Thank you! ☕");
                break;
            }

            Coffee coffee = CoffeeFactory.getCoffee(choice);
            if (coffee == null) {
                System.out.println("Invalid choice!");
                continue;
            }

            if (!inventory.available(coffee.getName())) {
                System.out.println("Out of stock!");
                continue;
            }

            System.out.print("Coffee % (50-100): ");
            int coffeePct = sc.nextInt();
            int milkPct = 100 - coffeePct;

            System.out.println("Temperature: 1.Warm 2.Hot 3.Extra Hot");
            int t = sc.nextInt();
            String temp = (t == 1) ? "Warm" : (t == 2) ? "Hot" : "Extra Hot";

            int price = calculatePrice(coffee.basePrice(), t);

            System.out.println("Total Price: ₹" + price);
PaymentStrategy payment = choosePaymentMethod();

if (payment != null && payment.pay(price)) {

    int change = payment.getPaidAmount() - price;

    coffee.showRecipe(coffeePct, milkPct, temp);
    coffee.procedure();
    inventory.reduce(coffee.getName());

    System.out.println("Coffee Dispensed ☕");

    if (change > 0) {
        System.out.println("Please collect your change: ₹" + change);
    }

} else {
    System.out.println("Payment failed!");
}

            System.out.print("Insert money: ");
            int money = sc.nextInt();

            if (money >= price) {
                coffee.showRecipe(coffeePct, milkPct, temp);
                coffee.procedure();
                inventory.reduce(coffee.getName());
            } else {
                System.out.println("Insufficient money!");
            }
        }
    }

    private int calculatePrice(int base, int temp) {
        if (temp == 2) return base + 10;
        if (temp == 3) return base + 20;
        return base;
    }

    private void showMenu() {
        System.out.println("\n--- Coffee Menu ---");
        System.out.println("1. Espresso ₹40");
        System.out.println("2. Latte ₹50");
        System.out.println("3. Cappuccino ₹60");
        System.out.println("4. Americano ₹45");
        System.out.println("5. Mocha ₹65");
        System.out.println("6. Exit");
        System.out.print("Choose option: ");
    }
}

