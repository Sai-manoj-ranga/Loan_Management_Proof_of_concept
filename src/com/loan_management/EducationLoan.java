package com.loan_management;

public class EducationLoan extends LoanSelection {

    int roi;
    int amount;
    int years;

    public boolean checkEligibility(Customer c) {

        if (c.getAge() < 16 || c.getAge() > 35) {
            System.out.println("Not Eligible: Student Age Criteria");
            return false;
        }

        if (c.getPercentage() < 50) {
            System.out.println("Minimum 50% Academic Marks Required");
            return false;
        }

        if (c.getCoApplicantSalary() < 15000) {
            System.out.println("Co-Applicant Income is Insufficient");
            return false;
        }

        if (c.getCoApplicantCreditScore() < 650) {
            System.out.println("Co-Applicant Credit Score is Less");
            return false;
        }

        System.out.println(
            "Student Satisfies Initial Education Loan Eligibility");

        return true;
    }

    public void applyEducationLoan(Customer c) {

        System.out.println("\n------ EDUCATION LOAN DETAILS ------");
        System.out.println("Enter the Student name: ");
        c.setStudName(sc.nextLine());
        System.out.println("Course Name: ");
        c.setCourseName(sc.nextLine());
        System.out.println("Enter the Institute Name: ");
        c.setInstitutionName(sc.nextLine());
        System.out.println("Enter the Guardian/Parent name: ");
        c.setCoApplicantName(sc.nextLine());
        System.out.println("Enter the Location: ");
        c.setStudyLocation(sc.nextLine());
        
        System.out.println("Select Education Loan Type:");

        System.out.println("1. Undergraduate Loan");
        System.out.println("2. Postgraduate Loan");
        System.out.println("3. Professional Course Loan");
        System.out.println("4. Study Abroad Loan");
        System.out.println("5. Diploma Loan");
        System.out.println("6. Vocational Course Loan");

        System.out.println("Enter Your Choice:");

        int choice = sc.nextInt();

        String loanType = "";

        int maxLoan = 0;

        switch (choice) {

            case 1:
                loanType = "Undergraduate Loan";
                maxLoan = 1000000;
                roi = 8;
                break;

            case 2:
                loanType = "Postgraduate Loan";
                maxLoan = 2000000;
                roi = 9;
                break;

            case 3:
                loanType = "Professional Course Loan";
                maxLoan = 3000000;
                roi = 10;
                break;

            case 4:
                loanType = "Study Abroad Loan";
                maxLoan = 5000000;
                roi = 11;
                break;

            case 5:
                loanType = "Diploma Loan";
                maxLoan = 500000;
                roi = 8;
                break;

            case 6:
                loanType = "Vocational Course Loan";
                maxLoan = 300000;
                roi = 7;
                break;

            default:
                System.out.println("Invalid Education Loan Type");
                return;
        }

        System.out.println("\nStudent Name: " + c.getStudName());

        System.out.println("Course Name: " + c.getCourseName());

        System.out.println("Institution Name: "
                + c.getInstitutionName());

        System.out.println("Maximum Eligible Loan Amount: "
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

            System.out.println(
                "Maximum Education Loan Tenure is 15 Years");

            return;
        }

        display(loanType, c);
    }

    void display(String loanType, Customer c) {

        System.out.println("\n-------- EDUCATION LOAN DETAILS --------");

        System.out.println("================================================");

        System.out.println("Student Name: " + c.getStudName());

        System.out.println("Loan Type: " + loanType);

        System.out.println("Course Name: " + c.getCourseName());

        System.out.println("Institution Name: "
                + c.getInstitutionName());

        System.out.println("Study Location: " + c.getStudyLocation());

        System.out.println("Academic Percentage: "
                + c.getPercentage() + "%");

        System.out.println("Co-Applicant Name: "
                + c.getCoApplicantName());

        System.out.println("Loan Amount: " + amount);

        System.out.println("Rate of Interest: " + roi + "%");

        System.out.println("Loan Tenure: " + years + " Years");

        System.out.println("Monthly EMI: "
                + emiCalculator(amount, roi, years));

        System.out.println("================================================");

        System.out.println("**** TERMS AND CONDITIONS APPLY ****");

        System.out.println("1. Confirmed admission letter must be submitted.");

        System.out.println("2. Institution recognition must be verified.");

        System.out.println("3. Academic certificates must be provided.");

        System.out.println("4. Fee structure must be submitted.");

        System.out.println("5. Co-applicant documents must be verified.");

        System.out.println("6. Loan amount must be used for educational purposes.");

        System.out.println("7. Repayment begins according to the agreed loan terms.");

    }
}

