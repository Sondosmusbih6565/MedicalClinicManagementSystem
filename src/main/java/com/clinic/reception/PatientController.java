package com.clinic.reception;

import com.clinic.shared.Patient;
import java.util.ArrayList;
import java.util.List;

/**
 * PatientController Class - Handles patient registration and management
 * This class is part of the Reception Package and manages patient records
 */
public class PatientController {
    private List<Patient> patientRecords;
    private int nextPatientID;

    /**
     * Constructor for PatientController
     * Initializes the patient records list and sets the starting patient ID
     */
    public PatientController() {
        patientRecords = new ArrayList<>();
        nextPatientID = 1001;
    }

    /**
     * Registers a new patient into the system
     * @param name The patient's full name
     * @param dateOfBirth The patient's date of birth
     * @param gender The patient's gender
     * @param phone The patient's phone number
     * @return True if registration is successful, false otherwise
     */
    public boolean registerNewPatient(String name, String dateOfBirth, String gender, String phone) {
        // Validate input
        if (name == null || name.isEmpty()) {
            System.out.println("✗ Registration failed: Patient name is required.");
            return false;
        }

        if (phone == null || phone.isEmpty()) {
            System.out.println("✗ Registration failed: Patient phone number is required.");
            return false;
        }

        // Create new patient
        Patient newPatient = new Patient(nextPatientID++, name, dateOfBirth, gender, phone);
        patientRecords.add(newPatient);

        System.out.println("✓ Patient registered successfully!");
        System.out.println("✓ Patient ID: " + newPatient.getPatientID());
        System.out.println("✓ Name: " + newPatient.getName());
        System.out.println("✓ Phone: " + newPatient.getPhone());
        System.out.println("✓ Registration Date: " + newPatient.getRegistrationDate());

        return true;
    }

    /**
     * Retrieves a patient by ID
     * @param patientID The patient's ID
     * @return The Patient object if found, null otherwise
     */
    public Patient getPatientByID(int patientID) {
        for (Patient patient : patientRecords) {
            if (patient.getPatientID() == patientID) {
                return patient;
            }
        }
        return null;
    }

    /**
     * Gets the total number of registered patients
     * @return The number of patients
     */
    public int getTotalPatients() {
        return patientRecords.size();
    }

    /**
     * Displays all registered patients
     */
    public void displayAllPatients() {
        if (patientRecords.isEmpty()) {
            System.out.println("No patients registered yet.");
        } else {
            System.out.println("\n=== All Registered Patients ===");
            for (Patient patient : patientRecords) {
                System.out.println(patient.toString());
            }
        }
    }
}
