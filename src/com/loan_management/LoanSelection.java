package com.loan_management;

import java.util.Scanner;

public class LoanSelection extends Customer{
	Scanner sc = new Scanner(System.in);

	public double emiCalculator(double loanAmount,
			double annualInterestRate,
			int loanTenure) {

		double monthlyRate = annualInterestRate / (12 * 100);

		int totalMonths = loanTenure * 12;

		double emi = (loanAmount * monthlyRate *
				Math.pow(1 + monthlyRate, totalMonths)) /
				(Math.pow(1 + monthlyRate, totalMonths) - 1);

		return emi;
	}


	public void selectLoanType(Customer c) {
		int choice;
			System.out.println("=======================================");
			System.out.println("Heartly welcome "+c.getCustomer_Name());
			System.out.println("RSM International Loan Application");
			System.out.println("=======================================");
			System.out.println("------------Select Loan Type-----------");
			System.out.println("1. Personal Loan");
			System.out.println("2. Home Loan");
			System.out.println("3. Education Loan");
			System.out.println("4. Vehicle Loan");
			System.out.println("5. Agriculture Loan");
			System.out.println("6. Gold Loan");
			System.out.println("7. Bussiness Loan");
			System.out.println("8. Exit");
			choice=sc.nextInt();
			switch(choice) {
			 case 1:
                 System.out.println("You selected Personal Loan.");
                 Personal_Loan p1 = new Personal_Loan();
                 if(p1.checkEligibilty(c)) {
                     p1.applyPersonalLoan();
                 }
                 break;

             case 2:
                 System.out.println("You selected Home Loan.");
                 HomeLoan h1=new HomeLoan();
                 h1.applyHomeLoan(c);
                 break;

             case 3:
                 System.out.println("You selected Education Loan.");
                 EducationLoan e1=new EducationLoan();
                 e1.applyEducationLoan(c);
                 break;

             case 4:
                 System.out.println("You selected Vehicle Loan.");
                 VehicleLoan v1=new VehicleLoan();
                 v1.applyVehicleLoan(c);
                 break;
             case 5:
            	 System.out.println("You selected Agriculture Loan.");
                 AgriLoan a1=new AgriLoan();
                 a1.applyAgriLoan(c);
                 break;
            	 
             case 6:
            	 System.out.println("You selected Gold Loan.");
                 GoldLoan g1=new GoldLoan();
                 g1.applyGoldLoan(c);
                 break;
            	 
             case 7:
            	 System.out.println("You selected Bussiness Loan.");
                 BussinessLoan b1=new BussinessLoan();
                 b1.applyBussinessLoan(c);
                 break;

             case 8:
                 System.out.println("Thank you for visiting RSM National Bank!");
                 break;

             default:
                 System.out.println("Invalid choice. Please select again.");
         }
}

}
