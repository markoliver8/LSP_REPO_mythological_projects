package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for Credit Card transactions.
 */
public class CreditCardPayment implements PaymentStrategy {
    /**
     * Returns the confirmation message for a Credit Card payment.
     *
     * @param amount amount to process
     * @return payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "Credit Card payment: $" + amount;
    }
}
