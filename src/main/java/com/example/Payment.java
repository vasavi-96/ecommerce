package com.example;

import java.util.UUID;

public class Payment {
    
    public enum PaymentMethod {
        CREDIT_CARD("Credit Card"),
        DEBIT_CARD("Debit Card"),
        PAYPAL("PayPal"),
        CASH("Cash on Delivery");
        
        private final String displayName;
        
        PaymentMethod(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    public boolean processPayment(double amount) {
        return amount > 0;
    }
    
    public boolean processPayment(double amount, PaymentMethod method) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
            return false;
        }
        
        String transactionId = generateTransactionId();
        System.out.println("\n========== PAYMENT PROCESSING ==========");
        System.out.println("Payment Method: " + method.getDisplayName());
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Status: SUCCESS");
        System.out.println("==========================================\n");
        
        return true;
    }
    
    public String generateTransactionId() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    public void displayPaymentMethods() {
        System.out.println("Available Payment Methods:");
        for (PaymentMethod method : PaymentMethod.values()) {
            System.out.println("  " + (method.ordinal() + 1) + ". " + method.getDisplayName());
        }
    }
    
    public PaymentMethod getPaymentMethod(int choice) {
        PaymentMethod[] methods = PaymentMethod.values();
        if (choice >= 1 && choice <= methods.length) {
            return methods[choice - 1];
        }
        return null;
    }
}

