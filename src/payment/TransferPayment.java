package payment;

public class TransferPayment implements PaymentStrategy {
    @Override
    public String getName() { return "Transfer"; }

    @Override
    public double processPayment(double amount) { return amount; }
}
