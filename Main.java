import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Main class - Demonstrates the complete Mini POS System
 * 
 * Features demonstrated:
 * ✅ Abstract classes and inheritance
 * ✅ Interface implementation (Notification)
 * ✅ Polymorphism (different Payment and Notification types)
 * ✅ Exception handling (PaymentException)
 * ✅ Transaction ID generation
 * ✅ Payment Status tracking (SUCCESS/FAILED/PENDING)
 * ✅ Transaction history storage
 * ✅ Multiple notification channels
 * ✅ Separation of concerns (POS, Payment, Notification, Transaction)
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   MINI POS SYSTEM - BY MOATAZ BENMA    ║");
        System.out.println("╚════════════════════════════════════════╝");

        // Initialize the POS system
        POS posSystem = new POS("TechStore - Downtown");

        // Add notification channels (demonstrating polymorphism)
        posSystem.addNotificationChannel(new EmailNotification());
        posSystem.addNotificationChannel(new SMSNotification());
        posSystem.addNotificationChannel(new PushNotification());

        // ========== TEST CASE 1: Credit Card Payment ==========
        System.out.println("\n\n========== TRANSACTION 1: Credit Card Payment ==========");
        Payment creditCardPayment = new CreditCardPayment(150.00, "1234-5678-9012-3456", "John Doe");
        List<String> recipients1 = Arrays.asList("john@example.com", "+1234567890", "USER_001");
        posSystem.processPayment(creditCardPayment, "John Doe", recipients1);

        // ========== TEST CASE 2: PayPal Payment ==========
        System.out.println("\n========== TRANSACTION 2: PayPal (E-Wallet) Payment ==========");
        Payment paypalPayment = new PayPalPayment(75.50, "jane.smith@example.com");
        List<String> recipients2 = Arrays.asList("jane.smith@example.com", "+9876543210", "USER_002");
        posSystem.processPayment(paypalPayment, "Jane Smith", recipients2);

        // ========== TEST CASE 3: Cryptocurrency Payment ==========
        System.out.println("\n========== TRANSACTION 3: Cryptocurrency (E-Wallet) Payment ==========");
        Payment cryptoPayment = new CryptoPayment(200.00, "0xABC123DEF456");
        List<String> recipients3 = Arrays.asList("alex@example.com", "+5555555555", "USER_003");
        posSystem.processPayment(cryptoPayment, "Alex Turner", recipients3);

        // ========== TEST CASE 4: Cash Payment ==========
        System.out.println("\n========== TRANSACTION 4: Cash Payment ==========");
        Payment cashPayment = new CashPayment(50.00, "REGISTER_01");
        List<String> recipients4 = Arrays.asList("manager@techstore.com", "+1111111111", "USER_004");
        posSystem.processPayment(cashPayment, "Maria Garcia", recipients4);

        // ========== TEST CASE 5: Bank Transfer Payment ==========
        System.out.println("\n========== TRANSACTION 5: Bank Transfer Payment ==========");
        Payment bankPayment = new BankTransferPayment(300.00, "Wells Fargo", "1234567890", "121000248");
        List<String> recipients5 = Arrays.asList("corporate@example.com", "+3333333333", "USER_005");
        posSystem.processPayment(bankPayment, "Corporate Client", recipients5);

        // ========== TEST CASE 6: Invalid Payment (Exception Handling) ==========
        System.out.println("\n========== TRANSACTION 6: Invalid Payment (Exception Test) ==========");
        Payment invalidPayment = new CreditCardPayment(-50.00, "1111-1111-1111-1111", "Invalid User");
        List<String> recipients6 = Arrays.asList("invalid@example.com", "+0000000000", "USER_006");
        posSystem.processPayment(invalidPayment, "Invalid User", recipients6);

        // ========== Display Reports ==========
        posSystem.displayTransactionHistory();
        posSystem.displaySummary();

        // ========== Bonus: Query transaction history ==========
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          BONUS FEATURES DEMO           ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        List<Transaction> history = posSystem.getTransactionHistory();
        System.out.println("\n✨ Accessing transaction history programmatically:");
        for (Transaction t : history) {
            System.out.println("  → " + t.getTransactionId() + " | $" + 
                             String.format("%.2f", t.getAmount()) + " | " + 
                             t.getPaymentMethod() + " | " + t.getStatus());
        }

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     END OF MINI POS SYSTEM DEMO        ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}
