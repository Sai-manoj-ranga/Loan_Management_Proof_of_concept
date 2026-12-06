package com.loan_management;

public class HomeLoan extends LoanSelection {

    int roi;
    int amount;
    int years;

    public boolean checkEligibility(Customer c) {

        if (c.getAge() < 22 || c.getAge() > 65) {
            System.out.println("Not Eligible: Age Criteria");
            return false;
        }

        if (c.getSalary() < 25000) {
            System.out.println("Insufficient Monthly Income");
            return false;
        }

        if (c.getCredit_Score() < 700) {
            System.out.println("Credit Score is less");
            return false;
        }

        System.out.println("Customer Satisfies Initial Home Loan Eligibility");
        return true;
    }

    public void applyHomeLoan(Customer c) {

        System.out.println("\nFill the Home Loan Details");
        
        if(c.getSalary()>25000&&c.getSalary()<=100000) {
        	System.out.println("You are Eligible for a Home Loan of upto 25 Lakhs");
        	System.out.println("Enter the Loan Amount:");
            amount = sc.nextInt();
        	roi=6;
        }
        else if(c.getSalary()>100000&&c.getSalary()<=200000) {
        	System.out.println("You are Eligible for a Home Loan of upto 50 Lakhs");
        	System.out.println("Enter the Loan Amount:");
            amount = sc.nextInt();
        	 if (amount <= 2500000) {
                 roi = 9;
             }
             else if (amount <= 5000000) {
                 roi = 8;
             }
        }
        else if(c.getSalary()>200000) {
        	System.out.println("You are Eligible for a Home Loan of upto 1 crore");
        	System.out.println("Enter the Loan Amount:");
            amount = sc.nextInt();
        	if (amount <= 2500000) {
                roi = 9;
            }
            else if (amount <= 5000000) {
                roi = 8;
            }
            else {
                roi = 7;
            }
        }
        else {
        	System.out.println("Sorry! Loan amount should be between 1 and 1 Crore");
            return;
        }

        System.out.println("Enter the Loan Tenure (in years):");
        years = sc.nextInt();

        if (years <= 0 || years > 30) {
            System.out.println("Maximum Home Loan Tenure is 30 Years");
            return;
        }

        display();
    }

    void display() {

        System.out.println("\n-------- HOME LOAN DETAILS --------");
        System.out.println("================================================");
        System.out.println("Loan Amount: " + amount);
        System.out.println("Rate of Interest: " + roi + "%");
        System.out.println("Loan Tenure: " + years + " Years");

        System.out.println("Monthly EMI: " +
                emiCalculator(amount, roi, years));

        System.out.println("================================================");

        System.out.println("**** TERMS AND CONDITIONS APPLY ****");

        System.out.println("1. Property documents must be verified.");
        System.out.println("2. Customer must maintain regular EMI payments.");
        System.out.println("3. Property will be mortgaged to the bank.");
        System.out.println("4. Late EMI payments may attract penal charges.");
    }
}

