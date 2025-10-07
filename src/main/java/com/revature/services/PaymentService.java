package com.revature.services;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    
    public boolean processPayment(double amount, String paymentMethod) {
        System.out.println("Processing " + paymentMethod + " payment of $" + amount);
        
        // Simulate payment processing
        boolean success = true; // In real app, this would call payment gateway
        
        if (success) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment failed!");
        }
        
        return success;
    }
    
    public String[] getSupportedPaymentMethods() {
        return new String[]{"CREDIT_CARD", "PAYPAL", "DEBIT_CARD"};
    }
}