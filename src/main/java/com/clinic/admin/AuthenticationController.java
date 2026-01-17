package com.clinic.admin;

import com.clinic.shared.User;
import java.util.HashMap;
import java.util.Map;

/**
 * AuthenticationController Class - Handles user authentication and login
 * This class is part of the Admin Package and manages user credentials
 */
public class AuthenticationController {
    private Map<String, User> userDatabase;

    /**
     * Constructor for AuthenticationController
     * Initializes the user database with sample users for testing
     */
    public AuthenticationController() {
        userDatabase = new HashMap<>();
        initializeUsers();
    }

    /**
     * Initializes sample users for testing purposes
     */
    private void initializeUsers() {
        userDatabase.put("admin", new User(1, "admin", "password123", "Admin", "admin@clinic.com", true));
        userDatabase.put("doctor", new User(2, "doctor", "doc123", "Doctor", "doctor@clinic.com", true));
        userDatabase.put("receptionist", new User(3, "receptionist", "rec123", "Receptionist", "receptionist@clinic.com", true));
        userDatabase.put("pharmacist", new User(4, "pharmacist", "pharm123", "Pharmacist", "pharmacist@clinic.com", true));
    }

    /**
     * Validates user credentials and performs login
     * @param username The user's username
     * @param password The user's password
     * @return The user's role if login is successful, null otherwise
     */
    public String login(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("ERROR: Username and password cannot be empty.");
            return null;
        }

        User user = userDatabase.get(username);
        if (user != null && user.getPassword().equals(password) && user.isActive()) {
            System.out.println("✓ Login successful for user: " + username);
            System.out.println("✓ Role: " + user.getRole());
            return user.getRole();
        } else {
            System.out.println("✗ Login failed: Invalid credentials or inactive user.");
            return null;
        }
    }

    /**
     * Retrieves a user from the database
     * @param username The username to search for
     * @return The User object if found, null otherwise
     */
    public User getUser(String username) {
        return userDatabase.get(username);
    }

    /**
     * Adds a new user to the database
     * @param username The new user's username
     * @param user The User object to add
     */
    public void addUser(String username, User user) {
        userDatabase.put(username, user);
    }
}
