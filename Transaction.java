import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction class - records all payment transaction details
 * Demonstrates data encapsulation and record keeping
 */
public class Transaction {
    
    private String transactionId;
    private double amount;
    private String paymentMethod;
    private Payment.PaymentStatus status;
    private LocalDateTime timestamp;
    private String customerInfo;

    public Transaction(Payment payment, String customerInfo) {
        this.transactionId = payment.getTransactionId();
        this.amount = payment.getAmount();
        this.paymentMethod = payment.getPaymentMethod();
        this.status = payment.getStatus();
        this.timestamp = LocalDateTime.now();
        this.customerInfo = customerInfo;
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Payment.PaymentStatus getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getCustomerInfo() {
        return customerInfo;
    }

    @Override
    public String toString() {
        return String.format(
            "Transaction{" +
            "ID='%s', Amount=$%.2f, Method='%s', Status=%s, Time=%s, Customer='%s'}",
            transactionId, amount, paymentMethod, status,
            timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
            customerInfo
        );
    }
}
