package payment;

public class CashPayment implements PaymentStrategy {
    @Override
    public String getName() { return "Cash"; }

    @Override
    public double processPayment(double amount) { return amount; }
}
