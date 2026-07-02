package payment;

public class PaymentFactory {
    public static PaymentStrategy createPayment(String type) {
        return switch (type.toLowerCase()) {
            case "cash" -> new CashPayment();
            case "qris" -> new QRISPayment();
            case "transfer" -> new TransferPayment();
            default -> throw new IllegalArgumentException("Metode pembayaran tidak tersedia");
        };
    }
}
