public class CheckingAccount extends BankAccount {

	// Cost to clear one check (15 cents)
	public static final double FEE = 0.15;

	/**
	 * Constructor creates a checking account for the given name
	 * with given initial amount. Appends "-10" to the
	 * base account number.
	 *
	 * @param name   account owner's name
	 * @param amount initial balance
	 */
	public CheckingAccount(String name, double amount) {
		super(name, amount);
		// append -10 to the account number via mutator
		String base = this.getAccountNumber();
		this.setAccountNumber(base + "-10");
	}

	/**
	 * Withdraw method that charges a fee for clearing check.
	 * Overrides the superclass withdraw
	 *
	 * @param amount the amount to withdraw (before fee)
	 * @return true if withdrawal (plus fee) succeeded, false otherwise
	 */
	@Override
	public boolean withdraw(double amount) {
		double total = amount + FEE;
		return super.withdraw(total);
	}

}
