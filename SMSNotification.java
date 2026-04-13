/**
 * SMS Notification Implementation
 */
public class SMSNotification implements Notification {

    @Override
    public void send(Payment payment, String recipient) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("📱 SMS NOTIFICATION");
        System.out.println("═══════════════════════════════════════");
        System.out.println("To: " + maskPhoneNumber(recipient));
        System.out.println("\n[Mini POS SMS]");
        System.out.println("Payment Confirmed!");
        System.out.println("TxnID: " + payment.getTransactionId());
        System.out.println("Amount: $" + String.format("%.2f", payment.getAmount()));
        System.out.println("Method: " + payment.getPaymentMethod());
        System.out.println("Status: " + payment.getStatus());
        System.out.println("═══════════════════════════════════════\n");
    }

    @Override
    public String getNotificationType() {
        return "SMS";
    }

    private String maskPhoneNumber(String phone) {
        if (phone.length() >= 10) {
            return phone.substring(0, 3) + "***" + phone.substring(phone.length() - 4);
        }
        return phone;
    }
}
