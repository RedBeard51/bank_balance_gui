package bank_balance_app;

import java.math.BigDecimal;

/**
 * A bank account balance that supports deposits and withdrawals.
 * Amounts can have at most two decimal places.
 */

public class BankAccount {

	private BigDecimal balance;

	/**
	 * Creates an account with the given starting balance.
	 * @throws IllegalArgumentException if the starting balance is negative or has more than two decimal places
	 */
	public BankAccount(BigDecimal startingBalance) {
		requireValidCents(startingBalance);
		if (startingBalance.signum() < 0) {
			throw new IllegalArgumentException("Starting balance cannot be negative.");
		}
		this.balance = startingBalance;
	}

	/**
	 * Adds the amount to the balance.
	 *
	 * @throws IllegalArgumentException if the amount is not positive or has more than two decimal places
	 */
	public void deposit(BigDecimal amount) {
		requirePositive(amount);
		balance = balance.add(amount);
	}
	
	/**
	 * Subtracts the amount from the balance.
	 *
	 * @throws IllegalArgumentException if the amount is not positive, has more than two decimal places, or exceeds the current balance
	 */
	public void withdraw(BigDecimal amount) {
		requirePositive(amount);
		if (amount.compareTo(balance) > 0) {
			throw new IllegalArgumentException("Insufficient funds for this withdrawal amount.");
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
		// stripTrailingZeros so input like 5.000 counts as two decimal places, not three
		if (amount.stripTrailingZeros().scale() > 2) {
			throw new IllegalArgumentException("Amount cannot have more than two decimal places.");
		}
	}
}
