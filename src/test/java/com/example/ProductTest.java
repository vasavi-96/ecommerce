package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductTest {
    
    @Test
    public void testProductCreation() {
        Product product = new Product(1, "Test Product", 10.0);
        assertEquals(1, product.getId());
        assertEquals("Test Product", product.getName());
        assertEquals(10.0, product.getPrice(), 0.01);
    }
    
    @Test
    public void testProductToString() {
        Product product = new Product(1, "Test Product", 10.0);
        String str = product.toString();
        assertTrue(str.contains("Test Product"));
    }
    
    @Test
    public void testProductWithAllFields() {
        Product product = new Product(2, "Laptop", 999.99, "High-performance laptop", "Electronics", 5);
        assertEquals(2, product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(999.99, product.getPrice(), 0.01);
        assertEquals("High-performance laptop", product.getDescription());
        assertEquals("Electronics", product.getCategory());
        assertEquals(5, product.getStockQuantity());
    }
    
    @Test
    public void testIsInStock() {
        Product productInStock = new Product(1, "Product", 10.0, "", "General", 5);
        Product productOutOfStock = new Product(2, "Product", 10.0, "", "General", 0);
        
        assertTrue(productInStock.isInStock());
        assertFalse(productOutOfStock.isInStock());
    }
    
    @Test
    public void testSetStockQuantity() {
        Product product = new Product(1, "Test Product", 10.0);
        assertEquals(10, product.getStockQuantity());
        
        product.setStockQuantity(5);
        assertEquals(5, product.getStockQuantity());
    }
    
    @Test
    public void testToDisplayString() {
        Product product = new Product(1, "Laptop", 999.99, "High-performance", "Electronics", 5);
        String display = product.toDisplayString();
        
        assertTrue(display.contains("Laptop"));
        assertTrue(display.contains("999.99"));
        assertTrue(display.contains("Electronics"));
    }
}

