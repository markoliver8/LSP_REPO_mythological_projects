package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for Bank Transfer transactions.
 */
public class BankTransferPayment implements PaymentStrategy {
    /**
     * Returns the confirmation message for a Bank Transfer payment.
     *
     * @param amount amount to process
     * @return payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}
