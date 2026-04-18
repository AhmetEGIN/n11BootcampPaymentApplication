# Payment Application

A flexible and extensible payment processing system that supports multiple payment methods with ease.

## Project Overview

This application provides a robust framework for handling different types of payment transactions. Whether it's credit cards, digital wallets, or other payment methods, this system is designed to process them seamlessly and extend to new payment types without modifying existing code.

The project demonstrates how to build a scalable payment infrastructure that can grow with your business requirements while maintaining clean and organized code architecture.

## Key Features

- **Multiple Payment Methods**: Currently supports Credit Card payments with easy addition of new methods
- **Type-Safe Requests**: Generic request handling with specific payment request classes for each payment type
- **Flexible Processing**: Extensible service layer that can handle any payment method
- **Dynamic Strategy Resolution**: Automatically resolves the appropriate payment handler based on payment type
- **Clean Architecture**: Well-organized package structure with separation of concerns

## How It Works

### Payment Request Flow

1. Create a payment request with the desired payment method details
2. Pass the request to the PaymentService
3. The service automatically determines which payment strategy to use
4. The appropriate payment handler processes the transaction
5. Confirmation is returned

### Core Components

**Model Layer**
- `PaymentRequest`: Abstract base class for all payment requests
- `CreditCardPaymentRequest`: Specific implementation for credit card payments
- `PaymentType`: Enum defining supported payment methods (CREDIT_CARD, PAYPAL, APPLEPAY)

**Service Layer**
- `PaymentService`: Interface defining payment processing contract
- `PaymentServiceImpl`: Concrete implementation that orchestrates payment processing

**Strategy Management**
- `PaymentStrategy`: Interface that each payment method must implement
- `CreditCardPaymentStrategy`: Implementation for processing credit card transactions
- `PaymentStrategyResolver`: Dynamically finds and returns the correct strategy for a given payment type

## Why This Architecture?

The application uses a pattern that allows each payment method to be completely independent. This approach provides several benefits:

- **Easy Expansion**: Adding PayPal or Apple Pay doesn't require changing existing code
- **Maintainability**: Each payment method is isolated in its own class
- **Testability**: Each payment handler can be tested independently
- **Clear Responsibility**: Each component has a single, well-defined purpose

## Adding a New Payment Method

Adding support for a new payment method is straightforward:

### Step 1: Create a Payment Request Class
```java
public class PayPalPaymentRequest extends PaymentRequest {
    private String email;
    private String transactionId;
    
    public PayPalPaymentRequest(double amount, String email, String transactionId) {
        super.setAmount(amount);
        this.email = email;
        this.transactionId = transactionId;
        super.setPaymentType(PaymentType.PAYPAL);
    }
    
    // Getters and setters
}
```

### Step 2: Create a Payment Strategy
```java
public class PayPalPaymentStrategy implements PaymentStrategy<PayPalPaymentRequest> {
    @Override
    public void pay(PayPalPaymentRequest request) {
        System.out.println("Processing PayPal payment for: " + request.getEmail());
        System.out.println("Amount: " + request.getAmount());
        System.out.println("PayPal payment completed successfully");
    }
    
    @Override
    public PaymentType getPaymentType() {
        return PaymentType.PAYPAL;
    }
}
```

### Step 3: Register the Strategy
In `Main.java`, add the new strategy to the list:
```java
final List<PaymentStrategy<?>> paymentStrategies = List.of(
    new CreditCardPaymentStrategy(),
    new PayPalPaymentStrategy()
);
```

That's it! The system will automatically use the PayPal handler when a PayPal payment request is processed.

## Usage Example

```java
// Create a payment request
PaymentRequest request = new CreditCardPaymentRequest(
    150.0,
    "4532-1234-5678-9010",
    "12/25",
    "123",
    "John Doe"
);

// Process the payment
PaymentService paymentService = new PaymentServiceImpl(paymentStrategyResolver);
paymentService.processPayment(request);
```

## Project Structure

```
src/main/java/com/egin/
├── model/
│   ├── enums/
│   │   └── PaymentType.java           # Supported payment methods
│   └── requests/
│       ├── PaymentRequest.java        # Abstract base request
│       └── CreditCardPaymentRequest.java
├── strategy/
│   ├── PaymentStrategy.java           # Strategy interface
│   └── CreditCardPaymentStrategy.java # Credit card implementation
├── service/
│   ├── PaymentService.java            # Service interface
│   └── impl/
│       └── PaymentServiceImpl.java     # Service implementation
├── resolver/
│   └── PaymentStrategyResolver.java   # Strategy resolver
└── Main.java                          # Application entry point
```


