/**
 * PayPal (E-Wallet) Payment Implementation
 */
public class PayPalPayment extends Payment {

    private String email;

    public PayPalPayment(double amount, String email) {
        super(amount);
        this.email = email;
    }

    @Override
    public void processPayment() throws PaymentException {
        if (amount <= 0) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid amount for PayPal payment");
        }
        if (email == null || !email.contains("@")) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid PayPal email address");
        }
        System.out.println("Paid $" + String.format("%.2f", amount) + " using PayPal (E-Wallet)");
        System.out.println("PayPal Email: " + maskEmail(email));
        this.status = PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal (E-Wallet)";
    }

    private String maskEmail(String email) {
        int atIndex = email.indexOf("@");
        if (atIndex > 1) {
            return email.charAt(0) + "*".repeat(Math.max(0, atIndex - 2)) + email.substring(atIndex - 1);
        }
        return email;
    }
}
