package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class CartTest {
    
    @Test
    public void testAddProduct() {
        Cart cart = new Cart();
        Product product = new Product(1, "Test Product", 10.0);
        cart.addProduct(product);
        assertEquals(1, cart.getItems().size());
    }
    
    @Test
    public void testRemoveProduct() {
        Cart cart = new Cart();
        Product product = new Product(1, "Test Product", 10.0);
        cart.addProduct(product);
        cart.removeProduct(product);
        assertEquals(0, cart.getItems().size());
    }
    
    @Test
    public void testGetTotal() {
        Cart cart = new Cart();
        Product product = new Product(1, "Test Product", 10.0);
        cart.addProduct(product);
        cart.addProduct(product);
        assertEquals(20.0, cart.getTotal(), 0.01);
    }
    
    @Test
    public void testClearCart() {
        Cart cart = new Cart();
        Product product = new Product(1, "Test Product", 10.0);
        cart.addProduct(product);
        cart.addProduct(product);
        
        assertFalse(cart.isEmpty());
        
        cart.clearCart();
        assertTrue(cart.isEmpty());
        assertEquals(0, cart.getTotal(), 0.01);
    }
    
    @Test
    public void testGetItemCount() {
        Cart cart = new Cart();
        Product product1 = new Product(1, "Product 1", 10.0);
        Product product2 = new Product(2, "Product 2", 20.0);
        
        cart.addProduct(product1);
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        assertEquals(3, cart.getItemCount());
    }
    
    @Test
    public void testIsEmpty() {
        Cart cart = new Cart();
        assertTrue(cart.isEmpty());
        
        Product product = new Product(1, "Test Product", 10.0);
        cart.addProduct(product);
        assertFalse(cart.isEmpty());
    }
    
    @Test
    public void testMultipleProductsTotal() {
        Cart cart = new Cart();
        Product product1 = new Product(1, "Laptop", 999.99);
        Product product2 = new Product(2, "Headphones", 149.99);
        
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        assertEquals(1149.98, cart.getTotal(), 0.01);
    }
}

