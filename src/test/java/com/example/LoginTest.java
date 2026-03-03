package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {
    
    @Test
    public void testAuthenticateSuccess() {
        Login login = new Login();
        assertTrue(login.authenticate("admin", "password123"));
    }
    
    @Test
    public void testAuthenticateFailure() {
        Login login = new Login();
        assertFalse(login.authenticate("user", "wrongpassword"));
    }
    
    @Test
    public void testRegisterNewUser() {
        Login login = new Login();
        assertTrue(login.register("newuser", "newpassword"));
        assertTrue(login.authenticate("newuser", "newpassword"));
    }
    
    @Test
    public void testRegisterDuplicateUser() {
        Login login = new Login();
        // admin already exists
        assertFalse(login.register("admin", "somepassword"));
    }
    
    @Test
    public void testUserExists() {
        Login login = new Login();
        assertTrue(login.userExists("admin"));
        assertFalse(login.userExists("nonexistent"));
    }
    
    @Test
    public void testAuthenticateWithRegisteredUser() {
        Login login = new Login();
        login.register("testuser", "testpass");
        assertTrue(login.authenticate("testuser", "testpass"));
        assertFalse(login.authenticate("testuser", "wrongpass"));
    }
}

