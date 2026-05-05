public class SavingsAccount extends BankAccount {

    // annual interest rate
    private double rate = 0.025;
    // counter for account number
    private int savingsNumber = 0;
    // hides the superclass accountNumber
    private String accountNumber;

    /**
     * Constructor creates a savings account for name with initial balance
     * The accountNumber is the superclass account number written with
     * a hyphen and the savingsNumber.
     *
     * @param name   owner name
     * @param amount initial balance
     */
    public SavingsAccount(String name, double amount) {
        super(name, amount);
        this.savingsNumber = 0;
        this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber;
    }

    /**
     * Copy constructor create another savings account for the same owner
     * Assigns savingsNumber to be one more than the original
     *
     * @param oldAccount the original savings account
     * @param amount     initial balance for the new account
     */
    public SavingsAccount(SavingsAccount oldAccount, double amount) {
        super(oldAccount, amount);
        this.savingsNumber = oldAccount.savingsNumber + 1;
        this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber;
    }

    /**
     * One month's interest posted to the account by calculating monthly
     * interest and depositing
     */
    public void postInterest() {
        double monthlyInterest = this.getBalance() * (rate / 12.0);
        this.deposit(monthlyInterest);
    }

    /**
     * Override getAccountNumber to return the subclass accountNumber
     *
     * @return the account number for this savings account
     */
    @Override
    public String getAccountNumber() {
        return this.accountNumber;
    }

}