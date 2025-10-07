package com.revature.services;

import org.springframework.stereotype.Service;
import com.revature.models.Book;

@Service
public class InvoiceService {
    
    public void generateInvoice(Book book, String customerName, String paymentMethod) {
        System.out.println("\n=== INVOICE ===");
        System.out.println("Customer: " + customerName);
        System.out.println("Book: " + book.getTitle() + " by " + book.getAuthor());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Price: $" + book.getPrice());
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Invoice Date: " + java.time.LocalDate.now());
        System.out.println("Invoice ID: INV-" + System.currentTimeMillis());
        System.out.println("================\n");
    }
    
    public void sendEmailConfirmation(String customerEmail, String bookTitle) {
        System.out.println("Sending email confirmation to: " + customerEmail);
        System.out.println("Subject: Your purchase of '" + bookTitle + "' is confirmed!");
    }
}