package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * E-Commerce Application
 * A full-featured shopping cart system with login, product catalog, cart management, and checkout.
 */
public class App {
    private static Login loginSystem;
    private static Cart cart;
    private static Payment payment;
    private static List<Product> productCatalog;
    private static String currentUser;
    private static Scanner scanner;

    public static void main(String[] args) {
        initializeComponents();
        showWelcomeScreen();
        mainMenu();
    }

    private static void initializeComponents() {
        loginSystem = new Login();
        cart = new Cart();
        payment = new Payment();
        scanner = new Scanner(System.in);
        currentUser = null;
        
        // Initialize product catalog
        productCatalog = new ArrayList<>();
        productCatalog.add(new Product(1, "Laptop", 999.99, "High-performance laptop", "Electronics", 5));
        productCatalog.add(new Product(2, "Smartphone", 699.99, "Latest smartphone model", "Electronics", 10));
        productCatalog.add(new Product(3, "Headphones", 149.99, "Noise-cancelling headphones", "Electronics", 15));
        productCatalog.add(new Product(4, "T-Shirt", 29.99, "Cotton t-shirt", "Clothing", 50));
        productCatalog.add(new Product(5, "Jeans", 59.99, "Denim jeans", "Clothing", 30));
        productCatalog.add(new Product(6, "Sneakers", 89.99, "Running shoes", "Clothing", 25));
        productCatalog.add(new Product(7, "Coffee Maker", 79.99, "Automatic coffee maker", "Home", 8));
        productCatalog.add(new Product(8, "Blender", 49.99, "High-speed blender", "Home", 12));
        productCatalog.add(new Product(9, "Desk Lamp", 34.99, "LED desk lamp", "Home", 20));
        productCatalog.add(new Product(10, "Backpack", 39.99, "Waterproof backpack", "Accessories", 35));
    }

    private static void showWelcomeScreen() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO E-COMMERCE STORE         ║");
        System.out.println("║        Your One-Stop Shop!             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }

    private static void mainMenu() {
        boolean running = true;
        while (running) {
            if (currentUser == null) {
                showGuestMenu();
            } else {
                showUserMenu();
            }
        }
    }

    private static void showGuestMenu() {
        System.out.println("========== MAIN MENU (Guest) ==========");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Browse Products");
        System.out.println("4. View Cart");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                handleLogin();
                break;
            case 2:
                handleRegister();
                break;
            case 3:
                browseProducts();
                break;
            case 4:
                cart.displayCart();
                break;
            case 5:
                System.out.println("Thank you for visiting! Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void showUserMenu() {
        System.out.println("========== MAIN MENU (" + currentUser + ") ==========");
        System.out.println("1. Browse Products");
        System.out.println("2. View Cart");
        System.out.println("3. Add Product to Cart");
        System.out.println("4. Remove Product from Cart");
        System.out.println("5. Checkout");
        System.out.println("6. View Order History");
        System.out.println("7. Logout");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                browseProducts();
                break;
            case 2:
                cart.displayCart();
                break;
            case 3:
                addToCart();
                break;
            case 4:
                removeFromCart();
                break;
            case 5:
                checkout();
                break;
            case 6:
                System.out.println("Order history feature coming soon!");
                break;
            case 7:
                handleLogout();
                break;
            case 8:
                System.out.println("Thank you for shopping with us! Goodbye, " + currentUser + "!");
                System.exit(0);
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void handleLogin() {
        System.out.println("\n========== LOGIN ==========");
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (loginSystem.authenticate(username, password)) {
            currentUser = username;
            System.out.println("Login successful! Welcome, " + currentUser + "!");
        } else {
            System.out.println("Login failed! Invalid username or password.");
        }
    }

    private static void handleRegister() {
        System.out.println("\n========== REGISTER ==========");
        System.out.print("Choose a username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Choose a password: ");
        String password = scanner.nextLine().trim();

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Username and password cannot be empty!");
            return;
        }

        if (loginSystem.register(username, password)) {
            System.out.println("Registration successful! You can now login.");
        } else {
            System.out.println("Registration failed! Username already exists.");
        }
    }

    private static void handleLogout() {
        currentUser = null;
        cart.clearCart();
        System.out.println("You have been logged out. Cart has been cleared.");
    }

    private static void browseProducts() {
        System.out.println("\n========== PRODUCT CATALOG ==========");
        System.out.println("---------------------------------------");
        for (Product product : productCatalog) {
            System.out.println(product.toDisplayString());
        }
        System.out.println("---------------------------------------\n");
    }

    private static void addToCart() {
        browseProducts();
        System.out.print("Enter the product ID to add to cart: ");
        int productId = getIntInput();

        Product selectedProduct = findProductById(productId);
        if (selectedProduct == null) {
            System.out.println("Product not found!");
            return;
        }

        if (!selectedProduct.isInStock()) {
            System.out.println("Sorry, this product is out of stock!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = getIntInput();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (quantity > selectedProduct.getStockQuantity()) {
            System.out.println("Sorry, only " + selectedProduct.getStockQuantity() + " items available in stock!");
            return;
        }

        for (int i = 0; i < quantity; i++) {
            cart.addProduct(selectedProduct);
        }
        System.out.println(quantity + " x " + selectedProduct.getName() + " added to cart!");
    }

    private static void removeFromCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        cart.displayCart();
        System.out.print("Enter the product name to remove: ");
        String productName = scanner.nextLine().trim();

        Product productToRemove = null;
        for (Product product : cart.getItems().keySet()) {
            if (product.getName().equalsIgnoreCase(productName)) {
                productToRemove = product;
                break;
            }
        }

        if (productToRemove == null) {
            System.out.println("Product not found in cart!");
            return;
        }

        System.out.print("Enter quantity to remove: ");
        int quantity = getIntInput();

        for (int i = 0; i < quantity; i++) {
            cart.removeProduct(productToRemove);
        }
        System.out.println(quantity + " x " + productToRemove.getName() + " removed from cart!");
    }

    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty! Add some products first.");
            return;
        }

        System.out.println("\n========== CHECKOUT ==========");
        cart.displayCart();

        System.out.println("Proceeding to payment...");
        payment.displayPaymentMethods();

        System.out.print("Select payment method (1-" + Payment.PaymentMethod.values().length + "): ");
        int paymentChoice = getIntInput();

        Payment.PaymentMethod selectedMethod = payment.getPaymentMethod(paymentChoice);
        if (selectedMethod == null) {
            System.out.println("Invalid payment method!");
            return;
        }

        double totalAmount = cart.getTotal();
        boolean paymentSuccess = payment.processPayment(totalAmount, selectedMethod);

        if (paymentSuccess) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║         ORDER CONFIRMATION             ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("Thank you for your purchase, " + currentUser + "!");
            System.out.println("Your order has been placed successfully.");
            System.out.println("Total amount paid: $" + String.format("%.2f", totalAmount));
            System.out.println("Payment method: " + selectedMethod.getDisplayName());
            System.out.println();
            
            // Clear the cart after successful checkout
            cart.clearCart();
        } else {
            System.out.println("Payment failed! Please try again.");
        }
    }

    private static Product findProductById(int id) {
        for (Product product : productCatalog) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private static int getIntInput() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

