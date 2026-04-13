/**
 * Credit Card Payment Implementation
 */
public class CreditCardPayment extends Payment {

    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(double amount, String cardNumber, String cardHolder) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void processPayment() throws PaymentException {
        if (amount <= 0) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid amount for credit card payment");
        }
        if (cardNumber == null || cardNumber.isEmpty()) {
            this.status = PaymentStatus.FAILED;
            throw new PaymentException("Invalid card number");
        }
        System.out.println("Paid $" + String.format("%.2f", amount) + " using Credit Card");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: " + maskCardNumber(cardNumber));
        this.status = PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() > 4) {
            return "*".repeat(cardNumber.length() - 4) + cardNumber.substring(cardNumber.length() - 4);
        }
        return cardNumber;
    }
}
