package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentTest {
    
    @Test
    public void testProcessPaymentPositive() {
        Payment payment = new Payment();
        assertTrue(payment.processPayment(100.0));
    }
    
    @Test
    public void testProcessPaymentNegative() {
        Payment payment = new Payment();
        assertFalse(payment.processPayment(-50.0));
    }
    
    @Test
    public void testProcessPaymentZero() {
        Payment payment = new Payment();
        assertFalse(payment.processPayment(0));
    }
    
    @Test
    public void testProcessPaymentWithMethod() {
        Payment payment = new Payment();
        // This tests the new processPayment with PaymentMethod
        // It should return true for positive amounts
        assertTrue(payment.processPayment(100.0, Payment.PaymentMethod.CREDIT_CARD));
    }
    
    @Test
    public void testProcessPaymentWithInvalidAmount() {
        Payment payment = new Payment();
        assertFalse(payment.processPayment(-10.0, Payment.PaymentMethod.DEBIT_CARD));
    }
    
    @Test
    public void testGenerateTransactionId() {
        Payment payment = new Payment();
        String txnId = payment.generateTransactionId();
        
        assertNotNull(txnId);
        assertTrue(txnId.startsWith("TXN-"));
        assertEquals(12, txnId.length()); // TXN- + 8 chars
    }
    
    @Test
    public void testGetPaymentMethod() {
        Payment payment = new Payment();
        
        assertEquals(Payment.PaymentMethod.CREDIT_CARD, payment.getPaymentMethod(1));
        assertEquals(Payment.PaymentMethod.DEBIT_CARD, payment.getPaymentMethod(2));
        assertEquals(Payment.PaymentMethod.PAYPAL, payment.getPaymentMethod(3));
        assertEquals(Payment.PaymentMethod.CASH, payment.getPaymentMethod(4));
    }
    
    @Test
    public void testGetPaymentMethodInvalid() {
        Payment payment = new Payment();
        
        assertNull(payment.getPaymentMethod(0));
        assertNull(payment.getPaymentMethod(5));
        assertNull(payment.getPaymentMethod(-1));
    }
    
    @Test
    public void testPaymentMethodEnumValues() {
        Payment.PaymentMethod[] methods = Payment.PaymentMethod.values();
        
        assertEquals(4, methods.length);
        assertEquals("Credit Card", Payment.PaymentMethod.CREDIT_CARD.getDisplayName());
        assertEquals("Debit Card", Payment.PaymentMethod.DEBIT_CARD.getDisplayName());
        assertEquals("PayPal", Payment.PaymentMethod.PAYPAL.getDisplayName());
        assertEquals("Cash on Delivery", Payment.PaymentMethod.CASH.getDisplayName());
    }
}

