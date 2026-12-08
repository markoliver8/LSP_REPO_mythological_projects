package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for PayPal transactions.
 */
public class PayPalPayment implements PaymentStrategy {
    /**
     * Returns the confirmation message for a PayPal payment.
     *
     * @param amount amount to process
     * @return payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "PayPal payment: $" + amount;
    }
}
