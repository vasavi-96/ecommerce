package com.example;

import java.util.HashMap;
import java.util.Map;

public class Login {
    private Map<String, String> users;
    
    public Login() {
        this.users = new HashMap<>();
        // Default admin user
        users.put("admin", "password123");
    }
    
    public boolean authenticate(String username, String password) {
        String storedPassword = users.get(username);
        return storedPassword != null && storedPassword.equals(password);
    }
    
    public boolean register(String username, String password) {
        if (users.containsKey(username)) {
            return false; // User already exists
        }
        users.put(username, password);
        return true;
    }
    
    public boolean userExists(String username) {
        return users.containsKey(username);
    }
    
    public void displayRegisteredUsers() {
        System.out.println("Registered users: " + users.keySet());
    }
}

