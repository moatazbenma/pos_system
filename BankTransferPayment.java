/**
 * Bank Transfer Payment Implementation
 */
public class BankTransferPayment extends Payment {

    private String bankName;
    private String accountNumber;
    private String routingNumber;

    public BankTransferPayment(double amount, String bankName, String accountNumber, String routingNumber) {
        super(amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.routingNumber = routingNumber;
    }

    @Override
    public void processPayment() throws PaymentException {
        if (amount <= 0) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid bank transfer amount");
        }
        if (accountNumber == null || accountNumber.isEmpty() || routingNumber == null || routingNumber.isEmpty()) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid bank account details");
        }
        System.out.println("Paid $" + String.format("%.2f", amount) + " using Bank Transfer");
        System.out.println("Bank: " + bankName);
        System.out.println("Account: " + maskAccountNumber(accountNumber));
        System.out.println("Routing: " + routingNumber);
        System.out.println("Transfer Status: INITIATED");
        this.status = PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentMethod() {
        return "Bank Transfer";
    }

    private String maskAccountNumber(String account) {
        if (account.length() > 4) {
            return "*".repeat(account.length() - 4) + account.substring(account.length() - 4);
        }
        return account;
    }
}
