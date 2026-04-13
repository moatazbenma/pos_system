import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;

/**
 * POS (Point of Sale) System class - manages payments and notifications
 * Demonstrates abstraction, polymorphism, and separation of concerns
 */
public class POS {
    
    private List<Transaction> transactionHistory;
    private List<Notification> notificationChannels;
    private String storeName;

    public POS(String storeName) {
        this.storeName = storeName;
        this.transactionHistory = new ArrayList<>();
        this.notificationChannels = new ArrayList<>();
    }

    /**
     * Add a notification channel
     * @param notification Notification implementation
     */
    public void addNotificationChannel(Notification notification) {
        notificationChannels.add(notification);
    }

    /**
     * Process payment and send notifications
     * @param payment Payment to process
     * @param customerInfo Customer information
     * @param notificationRecipients Recipients for notifications (email, phone, user ID, etc.)
     */
    public void processPayment(Payment payment, String customerInfo, List<String> notificationRecipients) {
        try {
            System.out.println("\n██████████ PROCESSING PAYMENT ██████████");
            System.out.println("Store: " + storeName);
            System.out.println("Customer: " + customerInfo);
            System.out.println();

            // Process the payment
            payment.processPayment();

            // Record transaction
            Transaction transaction = new Transaction(payment, customerInfo);
            transactionHistory.add(transaction);

            System.out.println("\n✓ Transaction ID: " + payment.getTransactionId());
            System.out.println("✓ Status: " + payment.getStatus());

            // Send notifications if available
            if (!notificationChannels.isEmpty() && !notificationRecipients.isEmpty()) {
                System.out.println("\n📨 SENDING NOTIFICATIONS...\n");
                for (int i = 0; i < notificationChannels.size() && i < notificationRecipients.size(); i++) {
                    notificationChannels.get(i).send(payment, notificationRecipients.get(i));
                }
            }

            System.out.println("██████████████████████████████████████\n");

        } catch (PaymentException e) {
            System.out.println("\n❌ PAYMENT FAILED: " + e.getMessage());
            System.out.println("██████████████████████████████████████\n");
            
            // Record failed transaction
            Transaction failedTransaction = new Transaction(payment, customerInfo);
            transactionHistory.add(failedTransaction);
        }
    }

    /**
     * Display transaction history
     */
    public void displayTransactionHistory() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    TRANSACTION HISTORY - " + storeName);
        System.out.println("╚════════════════════════════════════════╝");
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions recorded yet.");
        } else {
            System.out.println("\nTotal Transactions: " + transactionHistory.size());
            System.out.println("─────────────────────────────────────────\n");
            
            for (int i = 0; i < transactionHistory.size(); i++) {
                Transaction t = transactionHistory.get(i);
                System.out.printf("%d. %s\n", (i + 1), t);
            }
        }
        System.out.println();
    }

    /**
     * Get total revenue from successful transactions
     */
    public double getTotalRevenue() {
        double total = 0;
        for (Transaction t : transactionHistory) {
            if (t.getStatus() == Payment.PaymentStatus.SUCCESS) {
                total += t.getAmount();
            }
        }
        return total;
    }

    /**
     * Get successful transaction count
     */
    public int getSuccessfulTransactionCount() {
        int count = 0;
        for (Transaction t : transactionHistory) {
            if (t.getStatus() == Payment.PaymentStatus.SUCCESS) {
                count++;
            }
        }
        return count;
    }

    /**
     * Get failed transaction count
     */
    public int getFailedTransactionCount() {
        int count = 0;
        for (Transaction t : transactionHistory) {
            if (t.getStatus() == Payment.PaymentStatus.FAILED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Display system summary
     */
    public void displaySummary() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       POS SYSTEM SUMMARY - " + storeName);
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Total Transactions: " + transactionHistory.size());
        System.out.println("Successful: " + getSuccessfulTransactionCount());
        System.out.println("Failed: " + getFailedTransactionCount());
        System.out.println("Total Revenue: $" + String.format("%.2f", getTotalRevenue()));
        System.out.println("Active Notification Channels: " + notificationChannels.size());
        System.out.println("════════════════════════════════════════\n");
    }

    /**
     * Get transaction history list
     */
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
}
