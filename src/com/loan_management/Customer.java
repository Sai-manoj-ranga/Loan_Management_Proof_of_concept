
package com.loan_management;

import java.util.Scanner;

public class Customer extends Validations {

    private String customer_Name;
    private String hno;
    private String city;
    private String street;
    private String state;
    private String pincode;
    

    public String getCustomer_Name() {
		return customer_Name;
	}

	public void setCustomer_Name(String customer_Name) {
		this.customer_Name = customer_Name;
	}


    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===================================================");
        System.out.println("Welcome to RSM National Bank of India");
        System.out.println("===================================================");

        Customer c = new Customer();

        c.RegisterCustomerDetails();

        c.displayCustomerDetails();
        LoanSelection l=new LoanSelection();
        l.selectLoanType(c);
    }

    void RegisterCustomerDetails() {

        System.out.println("Enter Customer Name:");
        customer_Name = sc.nextLine();

        // AGE VALIDATION
        while (true) {
            System.out.println("Enter Age:");
            int age = Integer.parseInt(sc.nextLine());

            if (setAge(age)) {
                System.out.println("Age Validated");
                break;
            } else {
                System.out.println("Invalid Age. Enter again.");
            }
        }

        // GENDER VALIDATION
        while (true) {
            System.out.println("Enter Gender:");
            String gender = sc.nextLine();

            if (setGender(gender)) {
                System.out.println("Gender Validated");
                break;
            } else {
                System.out.println("Invalid Gender. Enter again.");
            }
        }

        // MOBILE VALIDATION
        while (true) {
            System.out.println("Enter Mobile Number:");
            String mobile = sc.nextLine();

            if (setMobile_Number(mobile)) {
                System.out.println("Mobile Number Validated");
                break;
            } else {
                System.out.println("Invalid Mobile Number. Enter again.");
            }
        }

        // EMAIL VALIDATION
        while (true) {
            System.out.println("Enter Email ID:");
            String email = sc.nextLine();

            if (setEmail_Id(email)) {
                System.out.println("Email Validated");
                break;
            } else {
                System.out.println("Invalid Email. Enter again.");
            }
        }

        // AADHAAR VALIDATION
        while (true) {
            System.out.println("Enter Aadhaar Number:");
            String aadhar = sc.nextLine();

            if (setAadhar_Number(aadhar)) {
                System.out.println("Aadhaar Validated");
                break;
            } else {
                System.out.println("Invalid Aadhaar. Enter again.");
            }
        }

        // PAN VALIDATION
        while (true) {
            System.out.println("Enter PAN Number:");
            String pan = sc.nextLine().toUpperCase();

            if (setPan_Number(pan)) {
                System.out.println("PAN Validated");
                break;
            } else {
                System.out.println("Invalid PAN. Enter again.");
            }
        }

        // ADDRESS DETAILS
        System.out.println("Enter House Number:");
        hno = sc.nextLine();

        System.out.println("Enter City:");
        city = sc.nextLine();

        System.out.println("Enter Street:");
        street = sc.nextLine();

        System.out.println("Enter State:");
        state = sc.nextLine();
        
        while (true) {
            System.out.println("Enter Pincode:");
            String pin = sc.nextLine();

            if (pin.matches("[1-9][0-9]{5}")) {
                pincode = pin;
                System.out.println("Pincode Validated");
                break;
            } else {
                System.out.println("Invalid Pincode. Enter again.");
            }
        }
        
        System.out.println("Enter the salary:");
        double sal=sc.nextDouble();
        setSalary(sal);
        
        System.out.println("Enter the Credit_Score:");
        int credit=sc.nextInt();
        setCredit_Score(credit);
        
    }

    void displayCustomerDetails() {

        System.out.println("\n========== CUSTOMER DETAILS ==========");

        System.out.println("Customer Name: " + customer_Name);
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Mobile: " + getMobile_Number());
        System.out.println("Email: " + getEmail_Id());
        System.out.println("Salary: "+getSalary());
        System.out.println("House Number: " + hno);
        System.out.println("City: " + city);
        System.out.println("Street: " + street);
        System.out.println("State: " + state);
        System.out.println("Pincode: " + pincode);
    }
}
