package com.revature.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.revature.models.Book;

@Service
public class BookService {
    
    private final PaymentService paymentService;
    private final InvoiceService invoiceService;
    
    // Constructor Injection - Spring will automatically inject dependencies
    @Autowired
    public BookService(PaymentService paymentService, InvoiceService invoiceService) {
        this.paymentService = paymentService;
        this.invoiceService = invoiceService;
        System.out.println("BookService created with dependencies injected!");
    }
    
    public boolean purchaseBook(Book book, String customerName, String customerEmail, String paymentMethod) {
        System.out.println("\n=== Processing Book Purchase ===");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Customer: " + customerName);
        
        // Step 1: Process payment using PaymentService dependency
        boolean paymentSuccess = paymentService.processPayment(book.getPrice(), paymentMethod);
        
        if (paymentSuccess) {
            // Step 2: Generate invoice using InvoiceService dependency
            invoiceService.generateInvoice(book, customerName, paymentMethod);
            
            // Step 3: Send confirmation email
            invoiceService.sendEmailConfirmation(customerEmail, book.getTitle());
            
            System.out.println("Book purchase completed successfully!");
            return true;
        } else {
            System.out.println("Book purchase failed due to payment issue!");
            return false;
        }
    }
    
    public void displaySupportedPaymentMethods() {
        String[] methods = paymentService.getSupportedPaymentMethods();
        System.out.println("Supported Payment Methods:");
        for (String method : methods) {
            System.out.println(" - " + method);
        }
    }
    
    // Business methods demonstrating dependency usage
    public void checkDependencies() {
        System.out.println("BookService dependencies check:");
        System.out.println("PaymentService: " + (paymentService != null ? "✓ Injected" : "✗ Missing"));
        System.out.println("InvoiceService: " + (invoiceService != null ? "✓ Injected" : "✗ Missing"));
    }
}