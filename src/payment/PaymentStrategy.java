package payment;

public interface PaymentStrategy {
    String getName();
    double processPayment(double amount);
}
