import java.util.Scanner;

public class CashPayment implements PaymentStrategy {

    private int paidAmount;

    public boolean pay(int price) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insert cash ₹: ");
        paidAmount = sc.nextInt();

        if (paidAmount >= price) {
            return true;
        } else {
            System.out.println("Not enough cash!");
            return false;
        }
    }

    public int getPaidAmount() {
        return paidAmount;
    }
}
  


