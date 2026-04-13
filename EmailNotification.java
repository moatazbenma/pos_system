import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Email Notification Implementation
 */
public class EmailNotification implements Notification {

    @Override
    public void send(Payment payment, String recipient) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("📧 EMAIL NOTIFICATION");
        System.out.println("═══════════════════════════════════════");
        System.out.println("To: " + recipient);
        System.out.println("Subject: Payment Confirmation - Transaction " + payment.getTransactionId());
        System.out.println("\nDear Customer,");
        System.out.println("\nYour payment has been processed successfully!");
        System.out.println("\nPayment Details:");
        System.out.println("  • Amount: $" + String.format("%.2f", payment.getAmount()));
        System.out.println("  • Payment Method: " + payment.getPaymentMethod());
        System.out.println("  • Transaction ID: " + payment.getTransactionId());
        System.out.println("  • Status: " + payment.getStatus());
        System.out.println("  • Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("\nThank you for your business!");
        System.out.println("═══════════════════════════════════════\n");
    }

    @Override
    public String getNotificationType() {
        return "EMAIL";
    }
}
