Question 1 — Design Explanation and Requirements Evolution

Part C — Design Explanation and Justification

A. Pattern Identification

The implementation uses the Strategy Pattern. The PaymentStrategy interface defines the common processPayment(double amount) operation. CreditCardPayment, PayPalPayment, and BankTransferPayment implement that interface and each produce the message for its own payment method.

PaymentProcessor is the context. It stores the currently selected strategy in its paymentStrategy field and delegates payment processing to that object. The setPaymentType(String paymentType) method selects a strategy. Since the field can be replaced, a client can change payment behavior at runtime while continuing to use the same PaymentProcessor instance.

The processPayment(double amount) method does not contain payment-type conditional logic. It checks that a strategy has been selected and then delegates to that strategy.

B. Design Justification

The original implementation placed every payment behavior inside one PaymentProcessor method using an if/else if chain. Adding another payment type would require modifying that method and adding another branch. This made the processor responsible for the details of every payment method.

The refactored implementation separates those behaviors into independent classes. Each payment class is responsible for its own payment message, while PaymentProcessor is responsible for holding and using the selected strategy. This improves separation of responsibilities and makes each payment behavior easier to understand and test independently.

The implementation supports runtime switching: a client can call setPaymentType several times on the same processor, and each payment uses the most recently selected strategy. It preserves the required output messages and does not reject zero or negative amounts. Unsupported names produce the required IllegalArgumentException message, and processing before a strategy is selected produces an IllegalStateException.

Adding a payment behavior is localized: a new class can implement PaymentStrategy without changing the existing payment strategy classes or the processPayment method. In this particular implementation, setPaymentType must also be updated so that clients can select the new strategy.

Part D — Requirements Evolution: Apple Pay and Google Pay

I would add ApplePayPayment and GooglePayPayment. Each class would implement PaymentStrategy and provide its own processPayment(double amount) implementation.

The PaymentStrategy interface would not need to change because both new classes can implement its existing method. The existing Credit Card, PayPal, and Bank Transfer strategy classes would remain unchanged.

I would modify PaymentProcessor.setPaymentType(String paymentType) to recognize the case-insensitive names APPLE_PAY and GOOGLE_PAY and assign an ApplePayPayment or GooglePayPayment object to paymentStrategy. The processPayment(double amount) method would not need to change because it delegates to whichever strategy is currently selected.