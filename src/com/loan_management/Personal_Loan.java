package com.loan_management;

public class Personal_Loan extends LoanSelection {
	int roi;
	int amount;
	int years;
	public boolean checkEligibilty(Customer c) {
		if(c.getAge()<21&&c.getAge()>65) {
			System.out.println("Not Eligible Age");
			return false;
		}
		if(c.getSalary()<10000) {
			System.out.println("Insufficient Monthly Income");
			return false;
		}
		if(c.getCredit_Score()<650) {
			System.out.println("Credit_Score is less");
			return false;
		}
		System.out.println("Customer Satisfies the initial Eligibility Check");
		return true;
	}

	public void applyPersonalLoan() {
		System.out.println("Fill the Loan details");
		System.out.println("Enter the Loan Amount: ");
		amount=sc.nextInt();
		if(amount<200000) {
			roi=10;
		}
		else if(amount>200000&&amount<=500000) {
			roi=9;
		}
		else if(amount>500000&&amount<=1000000) {
			roi=8;
		}
		else {
			System.out.println("Sorry we can't Provide personal Loan more than 1000000");
		}
		System.out.println("Enter the Loan Tenure: ");
		years=sc.nextInt();
		display();
	}
	void display() {
		System.out.println("-------- Personal Loan Details --------");
		System.out.println("===============================================================");
		System.out.println("Loan Amount: "+amount);
		System.out.println("Rate of Intrest: "+roi);
		System.out.println("Loan Tenure: "+years);
		System.out.println("Monthly Emi for "+years+": "+emiCalculator(amount,roi,years));
		System.out.println("===============================================================");
		System.out.println("****  Terms and Conditions Apply  ****");
		System.out.println("Monthly Emi should be paid on or within 5 days from the given date");
		System.out.println("Failure to pay a single Emi will be added to next month Emi along with the Intrest");
		System.out.println("Benefits: If the Total Loan successfully paid on time will lead to get bonus or immediate next Personal Loan.");
		
	}
	
}
