# Medical Clinic Management System (MCM)

## Project Overview

This project implements a core part of a Medical Clinic Management System, designed as a running project for the Software Engineering course. The system is developed from scratch in **Java** to demonstrate fundamental concepts of Object-Oriented Programming (OOP), system design, and testing methodologies without relying on external frameworks.

The system is structured using a package-based architecture to ensure modularity and maintainability, reflecting the design principles outlined in the Unified Modeling Language (UML) diagrams.

## Implemented Functionality

As per the assignment requirements, the following two critical use cases have been implemented:

1.  **User Login:** Handles user authentication and role-based access control (Admin, Doctor, Receptionist, Pharmacist).
2.  **Patient Registration:** Manages the creation and storage of new patient records.

## Project Structure

The project follows a standard Java package structure, organized by the system's functional modules:

```
MedicalClinicManagementSystem/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── clinic/
│                   ├── admin/             (AuthenticationController)
│                   ├── reception/         (PatientController)
│                   └── shared/            (User, Patient)
├── docs/                  (For project documentation, UML diagrams, etc.)
├── bin/                   (For compiled class files)
└── README.md
```

## How to Run the Application

This application is a console-based Java program.

### Prerequisites

*   Java Development Kit (JDK) 11 or higher installed.

### Steps to Run

1.  **Clone the Repository:**
    ```bash
    git clone [YOUR_GITHUB_REPO_URL]
    cd MedicalClinicManagementSystem
    ```

2.  **Compile the Source Code:**
    The compilation must be done from the root directory (`MedicalClinicManagementSystem`) to correctly handle the package structure.
    ```bash
    javac -d bin src/main/java/com/clinic/shared/*.java src/main/java/com/clinic/admin/*.java src/main/java/com/clinic/reception/*.java src/main/java/com/clinic/*.java
    ```

3.  **Execute the Main Class:**
    Run the compiled code from the `bin` directory.
    ```bash
    java -cp bin com.clinic.Main
    ```

The console output will demonstrate the successful execution of the Login and Patient Registration use cases, confirming the system's functionality.

## Testing

The system was tested using **Black-Box Testing** methodology, including Unit, Integration, and System testing. Detailed test cases are documented in the project report (Chapter 4).

| Test Case | Input | Expected Output |
| :--- | :--- | :--- |
| **Login (Admin)** | `admin`, `password123` | Successful login, Role: Admin |
| **Register Patient** | `Ali Ahmed`, `0599123456` | Successful registration, New Patient ID generated |

---
*This project was developed as part of the Software Engineering course.*
