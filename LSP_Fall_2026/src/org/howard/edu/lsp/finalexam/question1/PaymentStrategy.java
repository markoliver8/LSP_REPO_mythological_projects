package org.howard.edu.lsp.finalexam.question1;

/**
 * Defines the behavior required by a payment method.
 */
public interface PaymentStrategy {
    /**
     * Processes a payment and returns its confirmation message.
     *
     * @param amount amount to process
     * @return payment confirmation message
     */
    String processPayment(double amount);
}
