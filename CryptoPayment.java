/**
 * Cryptocurrency Payment Implementation
 */
public class CryptoPayment extends Payment {

    private String walletAddress;

    public CryptoPayment(double amount, String walletAddress) {
        super(amount);
        this.walletAddress = walletAddress;
    }

    @Override
    public void processPayment() throws PaymentException {
        if (amount <= 0) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid amount for cryptocurrency payment");
        }
        if (walletAddress == null || walletAddress.isEmpty()) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid wallet address");
        }
        System.out.println("Paid $" + String.format("%.2f", amount) + " using Cryptocurrency (E-Wallet)");
        System.out.println("Wallet Address: " + walletAddress);
        this.status = PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentMethod() {
        return "Cryptocurrency (E-Wallet)";
    }
}
