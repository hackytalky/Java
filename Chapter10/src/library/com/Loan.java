package library.com;

import java.util.Scanner;

class LoanMoney{
	private double annualInterestRate;
	private int numberOfYears;
	private double loanAmount;
	private java.util.Date loanDate;
	
	
	public LoanMoney() {
		this(2.5,1,1000);
	}
	
	public LoanMoney(double annualInterestRate, int numberOfYears, double loanAmount) {
		this.annualInterestRate = annualInterestRate;
		this.numberOfYears = numberOfYears;
		this.loanAmount = loanAmount;
		this.loanDate = new java.util.Date();
	}
	
	public double getAnnualInterestRate() {
		return annualInterestRate;
	}
	public void setAnnualInterestRate(double annualInterestRate) {
		this.annualInterestRate = annualInterestRate;
	}
	public int getNumberOfyears() {
		return numberOfYears;
	}
	public void setNumberOfYears(int numberOfYears) {
		this.numberOfYears = numberOfYears;
	}
	public double getLoanAmount() {
		return loanAmount;
	}
	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}
	public double getMonthlyPayment() {
		double monthlyInterestRate = annualInterestRate / 1200;
		double monthlyPayment = loanAmount * monthlyInterestRate / (1-(1/Math.pow(1 + monthlyInterestRate,  monthlyInterestRate * 12)));
		return monthlyPayment;
	}
	
	public double getTotalPayment() {
		double totalPayment = getMonthlyPayment() * numberOfYears * 12;
		return totalPayment;
	}
	public java.util.Date getLoanDate(){
		return loanDate;
	}
	
	
}
public class Loan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter annual interest rate, for example, 8.25");
		double annualInterestRate = input.nextDouble();
		
		System.out.println("Enter number of years as an integer: ");
		int numberOfYears = input.nextInt();
		
		System.out.println("Enter loan amount, for example, 1200000.95");
		double loanAmount = input.nextDouble();
		
		LoanMoney loan = new LoanMoney(annualInterestRate, numberOfYears, loanAmount);
		
		System.out.printf("The loan was created on %s\n", loan.getLoanDate().toString(), loan.getMonthlyPayment(),loan.getTotalPayment());
		
		
		input.close();
		
	}

}
