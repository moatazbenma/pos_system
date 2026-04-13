/**
 * Push Notification Implementation
 */
public class PushNotification implements Notification {

    @Override
    public void send(Payment payment, String recipient) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("🔔 PUSH NOTIFICATION");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Device User ID: " + recipient);
        System.out.println("\n[Mini POS App]");
        System.out.println("💰 Payment Successful!");
        System.out.println("\nTransaction: " + payment.getTransactionId());
        System.out.println("Amount: $" + String.format("%.2f", payment.getAmount()));
        System.out.println("Via: " + payment.getPaymentMethod());
        System.out.println("Status: " + payment.getStatus());
        System.out.println("\n[Tap to view details]");
        System.out.println("═══════════════════════════════════════\n");
    }

    @Override
    public String getNotificationType() {
        return "PUSH";
    }
}
