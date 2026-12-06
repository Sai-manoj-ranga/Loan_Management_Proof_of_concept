# Loan Management System – Java POC

## Project Description

Developed a console-based Loan Management System using Core Java to demonstrate Object-Oriented Programming concepts and real-world loan processing operations.

The application allows customers to register their details, validate customer information, select different loan categories, check eligibility criteria, enter loan requirements, and calculate monthly EMI.

## Features Implemented

- Customer registration and collection of personal details.
- Customer information validation.
- Mobile number, email, Aadhaar, PAN, age, gender, and credit score validation.
- Seven different loan categories:
  - Personal Loan
  - Home Loan
  - Education Loan
  - Vehicle Loan
  - Agriculture Loan
  - Gold Loan
  - Business Loan
- Separate eligibility checking methods for different loan categories.
- Loan-specific interest rates and maximum loan amounts.
- Loan amount and repayment tenure validation.
- Monthly EMI calculation.
- Display of loan details and terms and conditions.

## Concepts Used

- Core Java
- Object-Oriented Programming (OOP)
- Classes and Objects
- Inheritance
- Encapsulation
- Polymorphism
- Method Overriding / Method Implementation
- Conditional Statements (if-else)
- Switch Statements
- Methods and Method Reusability
- Scanner Class for User Input
- Regular Expressions (Regex) for Data Validation
- Mathematical Operations for EMI Calculation
- Getter and Setter Methods

## Technologies Used

- **Language:** Java
- **IDE:** Eclipse IDE
- **Platform:** Console-Based Application

## Project Structure

```text
loan_management/
│
└── src/
    └── com/
        └── loan_management/
            │
            ├── Customer.java
            ├── Validations.java
            ├── LoanSelection.java
            ├── Personal_Loan.java
            ├── HomeLoan.java
            ├── EducationLoan.java
            ├── VehicleLoan.java
            ├── AgriLoan.java
            ├── GoldLoan.java
            └── BussinessLoan.java
```

## EMI Calculation

Implemented a monthly EMI calculator using the standard reducing-balance formula:

EMI = P × R × (1 + R)^N / ((1 + R)^N - 1)

Where:

- P = Principal Loan Amount
- R = Monthly Interest Rate
- N = Total Number of Monthly Installments

## Author

**Sai Manoj Ranga**

GitHub: [Sai-manoj-ranga](https://github.com/Sai-manoj-ranga)

## Project Type

Java Console-Based Application | Proof of Concept (POC)
