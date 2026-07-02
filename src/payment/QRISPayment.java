package payment;

public class QRISPayment implements PaymentStrategy {
    @Override
    public String getName() { return "QRIS"; }

    @Override
    public double processPayment(double amount) { return amount; }
}
