package org.howard.edu.lsp.finalexam.question1;

/**
 * Uses a selectable payment strategy to process payments.
 */
public class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    /**
     * Creates a processor with no payment method selected.
     */
    public PaymentProcessor() {
        // A strategy is selected later through setPaymentType.
    }

    /**
     * Selects the payment strategy by its case-insensitive name.
     *
     * @param paymentType CREDIT, PAYPAL, or BANK
     * @throws IllegalArgumentException if the payment type is unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }

        switch (paymentType.toUpperCase(java.util.Locale.ROOT)) {
            case "CREDIT":
                paymentStrategy = new CreditCardPayment();
                break;
            case "PAYPAL":
                paymentStrategy = new PayPalPayment();
                break;
            case "BANK":
                paymentStrategy = new BankTransferPayment();
                break;
            default:
                throw new IllegalArgumentException("Unsupported payment type");
        }
    }

    /**
     * Processes an amount using the currently selected strategy.
     *
     * @param amount amount to process
     * @return payment confirmation message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment type has not been selected");
        }
        return paymentStrategy.processPayment(amount);
    }
}
