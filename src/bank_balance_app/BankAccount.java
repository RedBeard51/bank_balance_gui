package bank_balance_app;

import java.math.BigDecimal;

public class BankAccount {

	private BigDecimal balance;

	/** Constructor */
	public BankAccount(BigDecimal startingBalance) {
		requireValidCents(startingBalance);
		if (startingBalance.signum() < 0) {
			throw new IllegalArgumentException("Starting balance cannot be negative.");
		}
		this.balance = startingBalance;
	}

	/** Account actions */
	public void deposit(BigDecimal amount) {
		requirePositive(amount);
		balance = balance.add(amount);
	}
	
	public void withdraw(BigDecimal amount) {
		requirePositive(amount);
		if (amount.compareTo(balance) > 0) {
			throw new IllegalArgumentException("Insufficient funds for withdrawal amount.");
		}
		balance = balance.subtract(amount);
	}

	public BigDecimal getBalance() {
		return balance;
	}

	/** Helper Methods */
	private static void requirePositive(BigDecimal amount) {
		requireValidCents(amount);
		if (amount.signum() <= 0) {
			throw new IllegalArgumentException("Amount must be greater than zero.");
		}
	}

	private static void requireValidCents(BigDecimal amount) {
		if (amount.stripTrailingZeros().scale() > 2) {
			throw new IllegalArgumentException("Amount can't have more than two decimal places.");
		}
	}
}
