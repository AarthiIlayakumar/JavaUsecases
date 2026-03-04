package javaUseCase;

public class Balance 
{
	private int accNo;
    private String name;
    private String branch;
    private double balance;
    
    public Balance(int accNo, String name, String branch, double initialBalance) {
        this.accNo = accNo;
        this.name = name;
        this.branch = branch;
        this.balance = initialBalance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
    public void displayAccount() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("Balance: " + balance);

}
}
