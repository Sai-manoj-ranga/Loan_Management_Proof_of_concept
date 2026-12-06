package com.loan_management;


public class BussinessLoan extends LoanSelection {

	int roi;
	int amount;
	int years;

	public boolean checkEligibility(Customer c) {

		if (c.getAge() < 21 || c.getAge() > 65) {
			System.out.println("Not Eligible: Age Criteria");
			return false;
		}

		if (c.getSalary() < 25000) {
			System.out.println("Insufficient Business Income");
			return false;
		}

		if (c.getCredit_Score() < 700) {
			System.out.println("Credit Score is less");
			return false;
		}

		if (c.getBusinessExperience() < 1) {
			System.out.println("Minimum 1 Year Business Experience Required");
			return false;
		}

		if (c.getBusinessRegistration() == null ||
				c.getBusinessRegistration().isEmpty()) {

			System.out.println("Business Registration is Required");
			return false;
		}

		System.out.println("Customer Satisfies Initial Business Loan Eligibility");

		return true;
	}

	public void applyBussinessLoan(Customer c) {

		System.out.println("\n------ BUSINESS LOAN DETAILS ------");
		System.out.println("Enter the Bussiness Name");
        c.setBusinessName(sc.nextLine()+"\n");
        System.out.println("Enter the bussiness Type");
        c.setBusinessType(sc.nextLine());
        System.out.println("Enter the Annual Turn over");
        c.setAnnualTurnover(sc.nextDouble());

		System.out.println("Select Business Loan Purpose:");

		System.out.println("1. Startup Loan");
		System.out.println("2. Business Expansion Loan");
		System.out.println("3. Working Capital Loan");
		System.out.println("4. Machinery Loan");
		System.out.println("5. Commercial Property Loan");
		System.out.println("6. Inventory Loan");

		System.out.println("Enter Your Choice:");

		int choice = sc.nextInt();

		String purpose = "";

		switch (choice) {

		case 1:
			purpose = "Startup Loan";
			break;

		case 2:
			purpose = "Business Expansion Loan";
			break;

		case 3:
			purpose = "Working Capital Loan";
			break;

		case 4:
			purpose = "Machinery Loan";
			break;

		case 5:
			purpose = "Commercial Property Loan";
			break;

		case 6:
			purpose = "Inventory Loan";
			break;

		default:
			System.out.println("Invalid Loan Purpose");
			return;
		}

		double salary = c.getSalary();

		int maxLoan;

		if (salary <= 50000) {

			maxLoan = 500000;
			roi = 10;

		} else if (salary <= 100000) {

			maxLoan = 1000000;
			roi = 11;

		} else if (salary <= 200000) {

			maxLoan = 2500000;
			roi = 12;

		} else {

			maxLoan = 5000000;
			roi = 13;
		}

		System.out.println("\nBusiness Name: " + c.getBusinessName());
		System.out.println("Business Type: " + c.getBusinessType());
		System.out.println("Annual Turnover: " + c.getAnnualTurnover());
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

			System.out.println("Maximum Business Loan Tenure is 10 Years");

			return;
		}

		display(purpose, c);
	}

	void display(String purpose, Customer c) {

		System.out.println("\n-------- BUSINESS LOAN DETAILS --------");
		System.out.println("================================================");
		System.out.println("Business Name: " + c.getBusinessName());
		System.out.println("Business Type: " + c.getBusinessType());
		System.out.println("Loan Purpose: " + purpose);
		System.out.println("Loan Amount: " + amount);
		System.out.println("Rate of Interest: " + roi + "%");
		System.out.println("Loan Tenure: " + years + " Years");
		System.out.println("Monthly EMI: " +
				emiCalculator(amount, roi, years));
		System.out.println("================================================");

		System.out.println("**** TERMS AND CONDITIONS APPLY ****");
		System.out.println("1. Business registration documents must be verified.");
		System.out.println("2. Business income proof must be submitted.");
		System.out.println("3. Bank statements must be provided.");
		System.out.println("4. Loan amount must be used for business purposes.");
		System.out.println("5. Regular EMI payments must be maintained.");
		System.out.println("6. Bank may request collateral or guarantor.");

	}
}

