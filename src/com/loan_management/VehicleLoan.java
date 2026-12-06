package com.loan_management;

public class VehicleLoan extends LoanSelection {

    int roi;
    int amount;
    int years;

    public boolean checkEligibility(Customer c) {

        if (c.getAge() < 21 || c.getAge() > 60) {
            System.out.println("Not Eligible: Customer Age Criteria");
            return false;
        }

        if (c.getSalary() < 20000) {
            System.out.println("Minimum Monthly Salary of 20000 Required");
            return false;
        }

        if (c.getCredit_Score() < 650) {
            System.out.println("Credit Score is Insufficient");
            return false;
        }

        System.out.println("Customer Satisfies Initial Vehicle Loan Eligibility");
        return true;
    }

    public void applyVehicleLoan(Customer c) {

        System.out.println("\n------ VEHICLE LOAN DETAILS ------");


        System.out.println("Enter Vehicle Brand: ");
        c.setvBrand(sc.nextLine());

        System.out.println("Enter Vehicle Model: ");
        c.setvModel(sc.nextLine());

        System.out.println("Enter Dealer/Showroom Name: ");
        c.setShowRoomAdmin(sc.nextLine());

        System.out.println("Enter Vehicle Registration Location: ");
        c.setShowLocation(sc.nextLine());

        System.out.println("Select Vehicle Loan Type:");

        System.out.println("1. Two Wheeler Loan");
        System.out.println("2. Four Wheeler Loan");
        System.out.println("3. Electric Vehicle Loan");
        System.out.println("4. Commercial Vehicle Loan");
        System.out.println("5. Used Vehicle Loan");
        System.out.println("6. Heavy Vehicle Loan");

        System.out.println("Enter Your Choice:");

        int choice = sc.nextInt();

        String loanType = "";
        int maxLoan = 0;

        switch (choice) {

            case 1:
                loanType = "Two Wheeler Loan";
                maxLoan = 300000;
                roi = 9;
                break;

            case 2:
                loanType = "Four Wheeler Loan";
                maxLoan = 2500000;
                roi = 10;
                break;

            case 3:
                loanType = "Electric Vehicle Loan";
                maxLoan = 3000000;
                roi = 8;
                break;

            case 4:
                loanType = "Commercial Vehicle Loan";
                maxLoan = 5000000;
                roi = 11;
                break;

            case 5:
                loanType = "Used Vehicle Loan";
                maxLoan = 1500000;
                roi = 12;
                break;

            case 6:
                loanType = "Heavy Vehicle Loan";
                maxLoan = 10000000;
                roi = 12;
                break;

            default:
                System.out.println("Invalid Vehicle Loan Type");
                return;
        }

        System.out.println("\nVehicle Owner Name: " + c.getCustomer_Name());
        System.out.println("Vehicle Brand: " + c.getvBrand());
        System.out.println("Vehicle Model: " + c.getvModel());
        System.out.println("Maximum Eligible Loan Amount: " + maxLoan);

        System.out.println("Enter Required Loan Amount:");
        amount = sc.nextInt();

        if (amount <= 0 || amount > maxLoan) {
            System.out.println("Invalid Loan Amount");
            System.out.println("Maximum Eligible Amount: " + maxLoan);
            return;
        }

        System.out.println("Enter Loan Tenure (in years):");
        years = sc.nextInt();

        if (years <= 0 || years > 10) {
            System.out.println("Maximum Vehicle Loan Tenure is 10 Years");
            return;
        }

        display(loanType, c);
    }

    void display(String loanType, Customer c) {

        System.out.println("\n-------- VEHICLE LOAN DETAILS --------");

        System.out.println("================================================");

        System.out.println("Vehicle Owner Name: " + c.getCustomer_Name());

        System.out.println("Loan Type: " + loanType);

        System.out.println("Vehicle Brand: " + c.getvBrand());

        System.out.println("Vehicle Model: " + c.getvModel());

        System.out.println("Dealer/Showroom Name: " + c.getShowRoomAdmin());

        System.out.println("Registration Location: " + c.getShowLocation());

        System.out.println("Monthly Salary: " + c.getSalary());

        System.out.println("Loan Amount: " + amount);

        System.out.println("Rate of Interest: " + roi + "%");

        System.out.println("Loan Tenure: " + years + " Years");

        System.out.println("Monthly EMI: "
                + emiCalculator(amount, roi, years));

        System.out.println("================================================");

        System.out.println("**** TERMS AND CONDITIONS APPLY ****");

        System.out.println("1. Valid Driving License must be submitted.");

        System.out.println("2. Vehicle quotation must be provided.");

        System.out.println("3. Customer identity and address proof must be verified.");

        System.out.println("4. Vehicle insurance must be submitted.");

        System.out.println("5. Down payment must be paid by the customer.");

        System.out.println("6. Vehicle registration documents must be provided.");

        System.out.println("7. Loan repayment must be made within the agreed tenure.");

    }
}

