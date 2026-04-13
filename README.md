# Mini POS System - OOP Learning Project

A comprehensive Point of Sale (POS) system built with Java to demonstrate core Object-Oriented Programming (OOP) concepts.

## 📋 Project Overview

This Mini POS System is designed for small businesses to handle multiple payment methods and send notifications after each transaction. It serves as an educational project for students to master OOP principles.

## ✅ Mandatory Requirements

- [x] **Abstract Classes**: `Payment` is an abstract class with abstract methods
- [x] **Interfaces**: `Notification` interface for polymorphic notification implementations
- [x] **Polymorphism**: Multiple payment types (5+) and notification types (3+)
- [x] **Multiple Payment Methods**:
  - Credit Card
  - PayPal (E-Wallet)
  - Cryptocurrency (E-Wallet)
  - Cash
  - Bank Transfer
- [x] **Multiple Notification Types**:
  - Email
  - SMS
  - Push Notification
- [x] **Separation of Concerns**: Each class has a single responsibility

## ⭐ Advanced Features (Bonus)

- [x] **Transaction ID**: Unique identifier for each transaction (format: `TXN_[timestamp]_[random]`)
- [x] **Payment Status**: Three states - `SUCCESS`, `FAILED`, `PENDING`
- [x] **Exception Handling**: Custom `PaymentException` class with try-catch blocks
- [x] **Transaction History**: List-based storage of all transactions
- [x] **System Reports**: Summary statistics (total revenue, success/failure rates)

## 📁 Project Structure

```
pos_system/
├── Payment.java                 # Abstract base class
├── PaymentException.java        # Custom exception
├── CreditCardPayment.java      # Payment implementation
├── PayPalPayment.java          # Payment implementation
├── CryptoPayment.java          # Payment implementation
├── CashPayment.java            # Payment implementation
├── BankTransferPayment.java    # Payment implementation
├── Notification.java            # Interface for notifications
├── EmailNotification.java       # Notification implementation
├── SMSNotification.java         # Notification implementation
├── PushNotification.java        # Notification implementation
├── Transaction.java             # Transaction record class
├── POS.java                     # Main POS system manager
└── Main.java                    # Demo and test cases
```

## 🎓 OOP Concepts Demonstrated

### 1. **Abstraction**
- `Payment` abstract class defines common structure
- Abstract methods force subclasses to implement specific behavior

### 2. **Encapsulation**
- Private fields with public getters
- Data protection through controlled access

### 3. **Inheritance**
- All payment types extend `Payment` class
- Code reuse and consistent interface

### 4. **Polymorphism**
- Different payment methods process payments differently
- Different notifications send through different channels
- Single interface, multiple implementations

### 5. **Exception Handling**
- Custom `PaymentException` for payment-specific errors
- Try-catch blocks for robustness
- Proper error messages and logging

### 6. **Separation of Concerns**
- `Payment`: Handles payment processing
- `Notification`: Handles notifications
- `Transaction`: Records transaction details
- `POS`: Orchestrates the system

## 🚀 How to Run

### Compile
```bash
javac *.java
```

### Run
```bash
java Main
```

## 📊 Example Output

The program demonstrates:
1. **5 successful transactions** using different payment methods
2. **3 notification channels** for each successful transaction
3. **1 failed transaction** showing exception handling
4. **Transaction history** with details (ID, amount, method, status, timestamp)
5. **System summary** with statistics

## 🔧 How to Extend

### Add a New Payment Method
```java
public class ApplePayPayment extends Payment {
    // Implement abstract methods
    @Override
    public void processPayment() throws PaymentException { ... }
    
    @Override
    public String getPaymentMethod() { ... }
}
```

### Add a New Notification Type
```java
public class WhatsAppNotification implements Notification {
    @Override
    public void send(Payment payment, String recipient) { ... }
    
    @Override
    public String getNotificationType() { ... }
}
```

## 📚 Learning Outcomes

Students will understand:
- ✅ Abstract classes vs interfaces
- ✅ When to use inheritance vs composition
- ✅ Polymorphic method calls
- ✅ Exception handling best practices
- ✅ Data storage and retrieval
- ✅ Real-world OOP application

## 📝 Notes

- Transaction IDs are unique and automatically generated
- Each transaction is recorded regardless of success/failure
- Multiple notification channels can be active simultaneously
- The system is extensible for new payment methods and notification types

## 👨‍💻 Author

Created for educational purposes by **Moataz Benma**

---

**Happy Learning! 🎉**
