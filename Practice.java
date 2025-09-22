package com.Myfistproject;
class BankAccount{
	private String accountNumber;
	private double balance;
	public BankAccount(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getBalance() {
		return balance;
	}
	private void setBalance(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		if(amount > 0 ) {
			balance += amount;
			System.out.println("Deposited:-"+amount);
		}else {
			System.out.println("Deposit amout must be positive!");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount <= balance) {
			balance -= amount;
			System.out.println("Insufficient balance or invalid amount!");
		}else {
			System.out.println("Insufficient baance or invalid amount!");
		}
	}
}

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount account = new BankAccount("ACC12345", 5000);

        // Display initial balance
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Initial Balance: " + account.getBalance());

        // Deposit money
        account.deposit(1500);
        System.out.println("Balance after deposit: " + account.getBalance());

        // Withdraw money
        account.withdraw(2000);
        System.out.println("Balance after withdrawal: " + account.getBalance());

        // Try withdrawing more than available balance
        account.withdraw(6000);
        System.out.println("Final Balance: " + account.getBalance());

	}

}
