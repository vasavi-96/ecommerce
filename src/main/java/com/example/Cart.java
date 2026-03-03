package com.example;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Product, Integer> items;

    public Cart() {
        this.items = new HashMap<>();
    }

    public void addProduct(Product product) {
        if (items.containsKey(product)) {
            items.put(product, items.get(product) + 1);
        } else {
            items.put(product, 1);
        }
    }

    public void removeProduct(Product product) {
        if (items.containsKey(product)) {
            int quantity = items.get(product);
            if (quantity > 1) {
                items.put(product, quantity - 1);
            } else {
                items.remove(product);
            }
        }
    }

    public double getTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public Map<Product, Integer> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }

    public int getItemCount() {
        int count = 0;
        for (Integer quantity : items.values()) {
            count += quantity;
        }
        return count;
    }

    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        System.out.println("\n========== YOUR CART ==========");
        System.out.println("--------------------------------");
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            double subtotal = product.getPrice() * quantity;
            System.out.printf("%s x%d = $%.2f%n", 
                    product.getName(), quantity, subtotal);
        }
        System.out.println("--------------------------------");
        System.out.printf("Total: $%.2f%n", getTotal());
        System.out.printf("Total Items: %d%n", getItemCount());
        System.out.println("================================\n");
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

