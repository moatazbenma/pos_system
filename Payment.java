/**
 * Abstract Payment class - Base class for all payment methods
 * Demonstrates abstraction and encapsulation
 */
public abstract class Payment {

    protected double amount;
    protected String transactionId;
    protected PaymentStatus status;

    public enum PaymentStatus {
        SUCCESS, FAILED, PENDING
    }

    public Payment(double amount) {
        this.amount = amount;
        this.transactionId = generateTransactionId();
        this.status = PaymentStatus.PENDING;
    }

    /**
     * Abstract method for processing payment - subclasses must implement
     */
    public abstract void processPayment() throws PaymentException;

    /**
     * Abstract method for getting payment method name
     */
    public abstract String getPaymentMethod();

    /**
     * Generate unique transaction ID
     */
    protected String generateTransactionId() {
        return "TXN_" + System.currentTimeMillis() + "_" + (int) (Math.random() * 1000);
    }

    // Getters
    public double getAmount() {
        return amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
