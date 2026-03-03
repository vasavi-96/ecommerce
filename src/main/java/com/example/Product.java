package com.example;

public class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private String category;
    private int stockQuantity;

    public Product(int id, String name, double price) {
        this(id, name, price, "", "General", 10);
    }

    public Product(int id, String name, double price, String description, String category, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.stockQuantity = stockQuantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public boolean isInStock() {
        return stockQuantity > 0;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", stock=" + stockQuantity +
                '}';
    }

    public String toDisplayString() {
        return String.format("%d. %s - $%.2f | Category: %s | Stock: %d | %s", 
                id, name, price, category, stockQuantity, description);
    }
}

