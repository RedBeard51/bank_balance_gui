package bank_balance_app;

public class BankAccount {

	private String firstName;
	private String lastName;
	private int accountID;
	private double balance;

	public BankAccount() {
		balance = 0;
	}

	public void deposit(double deposit) {
		if (deposit <= 0) {
			throw new IllegalArgumentException("Deposit amount must be positive");
		}
		balance += deposit;
	}

	public void withdrawal(double withdrawal) {
		if (withdrawal <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be positive");
		}
		balance -= withdrawal;
	}

	public double getBalance() {
		return balance;
	}

	public void accountSummary() {
		System.out.println("First Name: " + firstName);
		System.out.println("Last Name: " + lastName);
		System.out.println("Account ID: " + accountID);
		System.out.printf("Account Balance: %.2f%n", balance);
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getAccountID() {
		return accountID;
	}

	public void setAccountID(int accountID) {
		this.accountID = accountID;
	}

}
