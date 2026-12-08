package org.howard.edu.lsp.finalexam.question1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests payment processing and runtime strategy selection.
 */
public class PaymentProcessorTest {
    private PaymentProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PaymentProcessor();
    }

    /** Verifies the Credit Card payment message. */
    @Test
    void testCreditCardPayment() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $100.0", processor.processPayment(100.0));
    }

    /** Verifies the PayPal payment message. */
    @Test
    void testPayPalPayment() {
        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $50.5", processor.processPayment(50.5));
    }

    /** Verifies the Bank Transfer payment message. */
    @Test
    void testBankTransferPayment() {
        processor.setPaymentType("BANK");
        assertEquals("Bank Transfer payment: $250.0", processor.processPayment(250.0));
    }

    /** Verifies that one processor can switch between all payment strategies. */
    @Test
    void testSwitchingPaymentTypes() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $100.0", processor.processPayment(100.0));

        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $100.0", processor.processPayment(100.0));

        processor.setPaymentType("BANK");
        assertEquals("Bank Transfer payment: $100.0", processor.processPayment(100.0));
    }

    /** Verifies that a previously selected strategy can be selected again. */
    @Test
    void testSwitchBackToOriginalPaymentType() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $200.0", processor.processPayment(200.0));

        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $200.0", processor.processPayment(200.0));

        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $200.0", processor.processPayment(200.0));
    }

    /** Verifies that zero and negative amounts retain the original behavior. */
    @Test
    void testZeroAndNegativeAmounts() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $0.0", processor.processPayment(0.0));

        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $-10.0", processor.processPayment(-10.0));
    }

    /** Verifies that payment type names are case-insensitive. */
    @Test
    void testCaseInsensitivePaymentType() {
        processor.setPaymentType("credit");
        assertEquals("Credit Card payment: $100.0", processor.processPayment(100.0));
    }

    /** Verifies the exception and message for an unsupported payment type. */
    @Test
    void testUnsupportedPaymentType() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> processor.setPaymentType("CRYPTO")
        );
        assertEquals("Unsupported payment type", exception.getMessage());
    }

    /** Verifies that processing before selecting a strategy is rejected. */
    @Test
    void testPaymentWithoutSelectingType() {
        assertThrows(IllegalStateException.class, () -> processor.processPayment(25.0));
    }
}
