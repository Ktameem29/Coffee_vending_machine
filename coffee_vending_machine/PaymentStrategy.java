public interface PaymentStrategy {
    boolean pay(int price);
    int getPaidAmount();
}

