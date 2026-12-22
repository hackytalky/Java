package inheritance.com;
import java.util.ArrayList;
import java.util.*;


public class ProgrammingExercise3 {
	static ArrayList <Account> acc = new ArrayList<>();
	
	public  static int  find(int number) {
		for(int i = 0;i< acc.size();i++) {
			if(acc.get(i).getId() == number) {
				return i;
			}
		}
		return -1;
	}
	public static void displayMenu() {
		System.out.println("Simple Bank Account");
		System.out.println("Choose your choices: ");
		System.out.println("1. Register");
		System.out.println("2. Withdraw");
		System.out.println("3. Deposit");
		System.out.println("4. Show Balance");
		System.out.println("5. Show Details");
		System.out.println("6. Exit");
	}
	
	public static void showDetails( int id) {
		
		System.out.println(acc.toString());
		System.out.println("Account Details:  ");
		System.out.println("Account ID : " + acc.get(id).getId());
		System.out.println("Account  Name: " + acc.get(id).getName());
		System.out.println("Balance: " + acc.get(id).getBalance());
		System.out.println("Monthly Interest Rate:  " + acc.get(id).getMonthlyInterestRate());
		System.out.println("Monthly Interest: :  " + acc.get(id).getMonthlyInterest());
		System.out.println("Annual Interest Balance:  " + acc.get(id).getTotalAnnualMoney());
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		int found = 0;
		int choice = 0;
		int min = 0;
		int number = 0;
		int deposit = 0;
		
		do {
			
			displayMenu();
			
			System.out.println("Choose: ");
			choice = input.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Register: ");
				input.nextLine();
				
				System.out.println("Name: ");
				String name = input.nextLine();
			
				System.out.println("ID");
				int id = input.nextInt();
				
				System.out.println("Initial Balance: ");
				double balance = input.nextDouble();
				
				System.out.println("Interest: ");
				double interest = input.nextDouble();
				
				acc.add(new Account(name,id,balance,interest));
				
				System.out.println("Account Created!");
				break;
				
			case 2:
				System.out.println("Enter id: ");
				number = input.nextInt();
				found = find(number);
				
				if(found == -1) {
					System.out.println("Not found!");
					break;
				}
				System.out.println("How much you want to withdraw?");
				min = input.nextInt();
				
				acc.get(found).getWithdraw(min);
		
				break;
				
			case 3:
				
				
				System.out.println("Enter id: ");
				number = input.nextInt();
				found = find(number);
				
				if(found == -1) {
					System.out.println("Not found!");
					break;
				}
				System.out.println("How much you want to deposit?");
				deposit = input.nextInt();
				
				acc.get(found).deposit(deposit);
				break;
			case 4:
				
				System.out.println("Enter id: ");
				number = input.nextInt();
				found = find(number);
				
				if(found == -1) {
					System.out.println("Not found!");
					break;
				}
				
				System.out.println("Balance: " + acc.get(found).getBalance());
				
				
				break;
				
			case 5:
				System.out.println("Enter id: ");
				number = input.nextInt();
				found = find(number);
				
				if(found == -1) {
					System.out.println("Not found!");
					break;
				}
				
				showDetails(found);
				break;
				
			}
		}while( choice != 6);
		input.close();
		
	}

}
class Account {
	private String name;
	private int id;
	private double balance;
	private double annualInterestRate;
	private java.util.Date dateCreated;
	
	Account(){
		
	}
	Account(String name,int id, double balance, double annualInterestRate){
		this.name = name;
		this.id = id;
		this.balance = balance;
		this.annualInterestRate = annualInterestRate;
		this.dateCreated = new java.util.Date();
	}
	public java.util.Date  getDate() {
		return dateCreated;
	}
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	public double getBalance() {
		return balance;
	}
	public double getAnnualInterest() {
		double res = annualInterestRate/100;
		return res;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void setAnnualInterest(double annualInterestRate) {
		this.annualInterestRate = annualInterestRate;
	}
		
	public double getMonthlyInterestRate() {
		return getAnnualInterest()/12;
	}
	public double getMonthlyInterest() {
		return balance  * getMonthlyInterestRate();
	}
	public double getTotalAnnualMoney() {
		return (balance + getMonthlyInterest()) * 12;
	}
	public String toString() {
		return "Date Created: " + getDate();
	}
	public void  getWithdraw(double amount) {
		if(amount > 0 && amount <= balance) {
	        balance -= amount;
	        System.out.println("Withdrawal successful!");
	    } else {
	        System.out.println("Invalid withdrawal amount!");
	    }
	}
	public void deposit(double money) {
		 if (money > 0) {
		        balance += money;
		        System.out.println("Deposit successful!");
		    } else {
		        System.out.println("Invalid deposit amount!");
		    }
	}
	
}
