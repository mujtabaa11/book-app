package com.revature;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.revature.services.BookService;
import com.revature.models.Book;

public class App {
    public static void main(String[] args) {
        
        // Initialize Spring container with annotation configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get BookService bean - Spring will automatically inject its dependencies
        BookService bookService = context.getBean(BookService.class);
        
        System.out.println("=== E-Commerce Book Store ===\n");
        
        // Check that dependencies were properly injected
        bookService.checkDependencies();
        
        // Display supported payment methods
        bookService.displaySupportedPaymentMethods();
        
        // Create some sample books
        Book book1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch", 54.99);
        Book book2 = new Book("978-1617294945", "Spring in Action", "Craig Walls", 49.99);
        
        // Test book purchases
        System.out.println("\n=== Test Purchase 1 ===");
        boolean success1 = bookService.purchaseBook(
            book1, "John Doe", "john.doe@email.com", "CREDIT_CARD"
        );
        
        System.out.println("\n=== Test Purchase 2 ===");
        boolean success2 = bookService.purchaseBook(
            book2, "Jane Smith", "jane.smith@email.com", "PAYPAL"
        );
        
        // Summary
        System.out.println("=== Purchase Summary ===");
        System.out.println("Purchase 1: " + (success1 ? "SUCCESS" : "FAILED"));
        System.out.println("Purchase 2: " + (success2 ? "SUCCESS" : "FAILED"));
        
        // Demonstrate getting beans directly from context
        System.out.println("\n=== Beans in Spring Context ===");
        String[] beanNames = context.getBeanDefinitionNames();
        for (String beanName : beanNames) {
            System.out.println("Bean: " + beanName);
        }
        
        ((AnnotationConfigApplicationContext) context).close();
    }
}