import java.util.Scanner;

public class CardPayment implements PaymentStrategy {

    private int paidAmount;

    public boolean pay(int price) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter card number: ");
        sc.nextLong();

        paidAmount = price;
        System.out.println("Card payment successful");
        return true;
    }

    public int getPaidAmount() {
        return paidAmount;
    }
}
