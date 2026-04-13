/**
 * Notification Interface - Base for all notification types
 * Demonstrates polymorphism - different implementations send notifications differently
 */
public interface Notification {
    
    /**
     * Send notification for a payment
     * @param payment The payment object
     * @param recipient The recipient identifier (email, phone, user ID, etc.)
     */
    void send(Payment payment, String recipient);

    /**
     * Get notification type
     * @return notification type name
     */
    String getNotificationType();
}
