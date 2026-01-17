package com.clinic.shared;

/**
 * User Class - Represents a user in the Medical Clinic Management System
 * This class is part of the Shared Package and is used by all modules
 */
public class User {
    private int userID;
    private String username;
    private String password;
    private String role;
    private String email;
    private boolean isActive;

    /**
     * Constructor for User class
     * @param userID Unique identifier for the user
     * @param username User's login username
     * @param password User's password
     * @param role User's role (Admin, Doctor, Receptionist, Pharmacist)
     * @param email User's email address
     * @param isActive Whether the user account is active
     */
    public User(int userID, String username, String password, String role, String email, boolean isActive) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
        this.isActive = isActive;
    }

    // Getters
    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters
    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "User{" +
                "userID=" + userID +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                ", email='" + email + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
