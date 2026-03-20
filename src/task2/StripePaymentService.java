package task2;

public class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Processing Stripe transaction: $" + totalAmount);
    }
}
