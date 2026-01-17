package com.clinic;

import com.clinic.admin.AuthenticationController;
import com.clinic.reception.PatientController;

/**
 * Main Class - Entry point for the Medical Clinic Management System
 * This class demonstrates the core functionality of the system
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Medical Clinic Management System");
        System.out.println("========================================\n");

        // Initialize controllers
        AuthenticationController authController = new AuthenticationController();
        PatientController patientController = new PatientController();

        // ===== TEST CASE 1: User Login =====
        System.out.println("\n--- TEST CASE 1: User Login ---");
        System.out.println("Attempting to login with username: admin, password: password123");
        String role = authController.login("admin", "password123");
        if (role != null) {
            System.out.println("Login Status: SUCCESS\n");
        } else {
            System.out.println("Login Status: FAILED\n");
        }

        // ===== TEST CASE 2: Patient Registration =====
        System.out.println("\n--- TEST CASE 2: Patient Registration ---");
        System.out.println("Registering new patient: Ali Ahmed, Phone: 0599123456");
        boolean registered1 = patientController.registerNewPatient("Ali Ahmed", "1990-05-15", "Male", "0599123456");
        System.out.println("Registration Status: " + (registered1 ? "SUCCESS" : "FAILED") + "\n");

        // ===== TEST CASE 3: Another Patient Registration =====
        System.out.println("\n--- TEST CASE 3: Another Patient Registration ---");
        System.out.println("Registering new patient: Sara Yaser, Phone: 0599987654");
        boolean registered2 = patientController.registerNewPatient("Sara Yaser", "1995-08-22", "Female", "0599987654");
        System.out.println("Registration Status: " + (registered2 ? "SUCCESS" : "FAILED") + "\n");

        // ===== Display all registered patients =====
        System.out.println("\n--- All Registered Patients ---");
        patientController.displayAllPatients();

        System.out.println("\n========================================");
        System.out.println("  Total Patients: " + patientController.getTotalPatients());
        System.out.println("========================================");
    }
}
