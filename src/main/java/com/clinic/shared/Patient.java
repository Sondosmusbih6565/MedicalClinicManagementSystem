package com.clinic.shared;

import java.time.LocalDate;

/**
 * Patient Class - Represents a patient in the Medical Clinic Management System
 * This class is part of the Shared Package and contains patient information
 */
public class Patient {
    private int patientID;
    private String name;
    private String dateOfBirth;
    private String gender;
    private String phone;
    private String email;
    private String address;
    private String medicalHistory;
    private String registrationDate;

    /**
     * Constructor for Patient class
     * @param patientID Unique identifier for the patient
     * @param name Patient's full name
     * @param dateOfBirth Patient's date of birth
     * @param gender Patient's gender
     * @param phone Patient's contact phone number
     */
    public Patient(int patientID, String name, String dateOfBirth, String gender, String phone) {
        this.patientID = patientID;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phone = phone;
        this.email = "";
        this.address = "";
        this.medicalHistory = "";
        this.registrationDate = LocalDate.now().toString();
    }

    // Getters
    public int getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientID=" + patientID +
                ", name='" + name + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", gender='" + gender + '\'' +
                ", phone='" + phone + '\'' +
                ", registrationDate='" + registrationDate + '\'' +
                '}';
    }
}
