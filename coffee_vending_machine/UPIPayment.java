import java.util.Scanner;

public class UPIPayment implements PaymentStrategy {

    private int paidAmount;

    public boolean pay(int price) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter UPI ID: ");
        sc.next();

        paidAmount = price; // exact debit
        System.out.println("UPI payment successful");
        return true;
    }

    public int getPaidAmount() {
        return paidAmount;
    }
}
