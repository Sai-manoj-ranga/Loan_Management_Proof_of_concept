package com.loan_management;

public class GoldLoan extends LoanSelection {

	int roi;
	int amount;
	int years;
	double goldWeight;
	double goldRate;
	double goldValue;
	double maxLoan;
	int goldPurity;
	int ltv;
	String goldType;

	public boolean checkEligibility(Customer c) {
		if (c.getAge() < 18 || c.getAge() > 70) {
			System.out.println("Not Eligible: Age Criteria");
			return false;
		}
		System.out.println("Customer Satisfies Initial Gold Loan Eligibility");
		return true;
	}

	public void applyGoldLoan(Customer c) {

		System.out.println("\n------ GOLD LOAN DETAILS ------");
		System.out.println("Select Gold Type:");

		System.out.println("1. Gold Jewellery");
		System.out.println("2. Gold Ornaments");
		System.out.println("3. Gold Coins");

		System.out.println("Enter Your Choice:");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			goldType = "Gold Jewellery";
			break;
		case 2:
			goldType = "Gold Ornaments";
			break;
		case 3:
			goldType = "Gold Coins";
			break;
		default:
			System.out.println("Invalid Gold Type");
			return;
		}

		System.out.println("\nEnter Gold Weight (in grams):");
		goldWeight = sc.nextDouble();
		if (goldWeight < 5 || goldWeight <= 0) {
			System.out.println("Minimum 5 Grams of Gold Required");
			return;
		}
		System.out.println("\nSelect Gold Purity:");
		System.out.println("1. 18 Karat");
		System.out.println("2. 20 Karat");
		System.out.println("3. 22 Karat");
		System.out.println("4. 24 Karat");
		System.out.println("Enter Your Choice:");
		int purityChoice = sc.nextInt();

		switch (purityChoice) {

		case 1:
			goldPurity = 18;
			break;

		case 2:
			goldPurity = 20;
			break;

		case 3:
			goldPurity = 22;
			break;

		case 4:
			goldPurity = 24;
			break;

		default:
			System.out.println("Invalid Gold Purity");
			return;
		}

		System.out.println("\nEnter Assessed Gold Rate Per Gram:");
		goldRate = sc.nextDouble();
		if (goldRate <= 0) {
			System.out.println("Invalid Gold Rate");
			return;
		}


		goldValue = goldWeight * goldRate;
		System.out.println("\n------ GOLD VALUATION ------");
		System.out.println("Gold Type: " + goldType);
		System.out.println("Gold Weight: " + goldWeight + " Grams");
		System.out.println("Gold Purity: " + goldPurity + " Karat");
		System.out.println("Gold Rate Per Gram: " + goldRate);
		System.out.println("Total Gold Value: " + goldValue);
		System.out.println("\nEnter Required Loan Amount:");
		amount = sc.nextInt();
		if (amount <= 0) {
			System.out.println("Invalid Loan Amount");
			return;
		}

		if (amount <= 250000) {

			ltv = 85;
			roi = 9;

		} else if (amount <= 500000) {

			ltv = 80;
			roi = 10;

		} else {

			ltv = 75;
			roi = 11;
		}

		maxLoan = goldValue * ltv / 100;
		if (amount > maxLoan) {
			System.out.println("\nLoan Amount Exceeds Gold Value Limit");
			System.out.println("Maximum Eligible Loan Amount: "
					+ maxLoan);
			System.out.println("Applicable LTV: " + ltv + "%");
			return;
		}

		System.out.println("\nEnter Loan Tenure (in years):");
		years = sc.nextInt();
		if (years <= 0 || years > 3) {
			System.out.println("Maximum Gold Loan Tenure is 3 Years");
			return;
		}

		display(c);
	}

	void display(Customer c) {
		System.out.println("\n-------- GOLD LOAN DETAILS --------");
		System.out.println("================================================");
		System.out.println("Customer Name: " + c.getCustomer_Name());
		System.out.println("Gold Type: " + goldType);
		System.out.println("Gold Weight: " + goldWeight + " Grams");
		System.out.println("Gold Purity: " + goldPurity + " Karat");
		System.out.println("Gold Value: " + goldValue);
		System.out.println("Loan Amount: " + amount);
		System.out.println("Loan To Value Ratio: " + ltv + "%");
		System.out.println("Rate of Interest: " + roi + "%");
		System.out.println("Loan Tenure: " + years + " Years");
		System.out.println("Monthly EMI: "
				+ emiCalculator(amount, roi, years));
		System.out.println("================================================");

		System.out.println("**** TERMS AND CONDITIONS APPLY ****");
		System.out.println("1. Original gold ornaments must be pledged.");
		System.out.println("2. Gold purity and weight must be verified.");
		System.out.println("3. Gold valuation will be performed by an authorized evaluator.");
		System.out.println("4. Loan amount depends on gold value and applicable LTV.");
		System.out.println("5. Pledged gold will be stored securely by the bank.");
		System.out.println("6. Regular repayment must be maintained.");
		System.out.println("7. Gold will be returned after complete loan repayment.");
		System.out.println("8. Default may result in auction of pledged gold "
				+ "as per applicable rules.");
	}
}
