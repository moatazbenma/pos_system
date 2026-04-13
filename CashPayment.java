/**
 * Cash Payment Implementation
 */
public class CashPayment extends Payment {

    private String registerId;

    public CashPayment(double amount, String registerId) {
        super(amount);
        this.registerId = registerId;
    }

    @Override
    public void processPayment() throws PaymentException {
        if (amount <= 0) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid cash amount");
        }
        if (registerId == null || registerId.isEmpty()) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid register ID");
        }
        System.out.println("Paid $" + String.format("%.2f", amount) + " using Cash");
        System.out.println("Register ID: " + registerId);
        System.out.println("Cash Count: APPROVED");
        this.status = PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentMethod() {
        return "Cash";
    }
}
