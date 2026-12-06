package com.loan_management;

public class AgriLoan extends LoanSelection {

    int roi;
    int amount;
    int years;

    public boolean checkEligibility(Customer c) {

        if (c.getAge() < 18 || c.getAge() > 65) {
            System.out.println("Not Eligible: Age Criteria");
            return false;
        }

        if (c.getSalary() < 10000) {
            System.out.println("Insufficient Monthly Income");
            return false;
        }

        if (c.getCredit_Score() < 650) {
            System.out.println("Credit Score is less");
            return false;
        }

        if (c.getLandArea() < 1) {
            System.out.println("Minimum 1 Acre of Agricultural Land Required");
            return false;
        }

        System.out.println(
            "Customer Satisfies Initial Agriculture Loan Eligibility");

        return true;
    }

    public void applyAgriLoan(Customer c) {

        System.out.println("\n------ AGRICULTURE LOAN DETAILS ------");

        System.out.println("Select Loan Purpose:");
        System.out.println("1. Crop Loan");
        System.out.println("2. Equipment Loan");
        System.out.println("3. Irrigation Loan");
        System.out.println("4. Land Development Loan");
        System.out.println("5. Dairy Loan");
        System.out.println("6. Poultry Loan");

        System.out.println("Enter Your Choice:");
        int choice = sc.nextInt();

        String purpose = "";

        switch (choice) {

            case 1:
                purpose = "Crop Loan";
                break;

            case 2:
                purpose = "Equipment Loan";
                break;

            case 3:
                purpose = "Irrigation Loan";
                break;

            case 4:
                purpose = "Land Development Loan";
                break;

            case 5:
                purpose = "Dairy Loan";
                break;

            case 6:
                purpose = "Poultry Loan";
                break;

            default:
                System.out.println("Invalid Loan Purpose");
                return;
        }

        double salary = c.getSalary();
        int maxLoan;

        if (salary <= 25000) {

            maxLoan = 200000;
            roi = 7;

        } else if (salary <= 50000) {

            maxLoan = 500000;
            roi = 8;

        } else if (salary <= 100000) {

            maxLoan = 1000000;
            roi = 9;

        } else {

            maxLoan = 2000000;
            roi = 10;
        }

        System.out.println("\nYour Eligible Maximum Loan Amount: "
                + maxLoan);

        System.out.println("Enter Required Loan Amount:");
        amount = sc.nextInt();

        if (amount <= 0 || amount > maxLoan) {

            System.out.println("Invalid Loan Amount");
            System.out.println("Maximum Eligible Amount: " + maxLoan);
            return;
        }

        System.out.println("Enter Loan Tenure (in years):");
        years = sc.nextInt();

        if (years <= 0 || years > 15) {

            System.out.println("Agriculture Loan Tenure "
                    + "Must Be Between 1 and 15 Years");

            return;
        }

        display(purpose, c);
    }

    void display(String purpose, Customer c) {

        System.out.println("\n------ AGRICULTURE LOAN DETAILS ------");

        System.out.println("================================================");

        System.out.println("Loan Type: " + purpose);

        System.out.println("Loan Amount: " + amount);

        System.out.println("Rate of Interest: " + roi + "%");

        System.out.println("Loan Tenure: " + years + " Years");

        System.out.println("Agricultural Land: "
                + c.getLandArea() + " Acres");

        System.out.println("Monthly EMI: "
                + emiCalculator(amount, roi, years));

        System.out.println("================================================");

        System.out.println("**** TERMS AND CONDITIONS APPLY ****");

        System.out.println("1. Agricultural land documents must be verified.");

        System.out.println("2. Loan amount must be used for agricultural purposes.");

        System.out.println("3. Required crop or equipment documents must be submitted.");

        System.out.println("4. Regular EMI or repayment installments must be maintained.");

        System.out.println("5. Bank may inspect agricultural land and loan utilization.");

        System.out.println("6. Late payments may attract penal charges.");

    }
}

