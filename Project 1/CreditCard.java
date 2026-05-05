/**********************************************************************
* Name: Sarika Deol
* Project 1: Credit Card Class
* Date:10/15/2025
* Description
* This program allows users to interact with all of the different features
of a credit card.
*********************************************************************/

public class CreditCard {
    //an Person object called owner
    private Person owner;
    //a Money object called balance
    private Money balance;
    //a Money object called creditLimit
    private Money creditLimit;

    /**
     * constructor  takes owner and credit limit.
     * start balance to $0.00.
     * @param owner Person who owns credit card
     * @param creditLimit Credit limit for the person
     */
    public CreditCard(Person owner, Money creditLimit) {
        this.owner = owner;
        this.creditLimit = new Money(creditLimit); // Copy constructor
        this.balance = new Money(0); // Start with zero balance
    }

    /**
     * Returns the current balance.
     * @return the balance for the card
     */
    public Money getBalance() {
        return this.balance;
    }

    /**
     * Allows user to get the credit limit.
     * @return the credit limit for card
     */
    public Money getCreditLimit() {
        return this.creditLimit;
    }

    /**
     * Gets to owner information as a string.
     * @return owner information
     */
    public String getPersonals() {
        return owner.toString();
    }

    /**
     * Change the balance of the card by taking money from it
     * If the new balance would go over credit limit, cancel the charge
     * @param amount The amount to charge.
     */
    public void charge(Money amount) {
        // store the new balance after adding the charge
        Money newBalance = balance.add(amount);
        //
        if (newBalance.compareTo(creditLimit) > 0) {
            System.out.println("Exceeds credit limit");
        } else {
            balance = newBalance;
            System.out.println("Charge: " + amount);
        }
    }

    /**
     * Makes a payment by subtracting the deposited amount from the balance.
     * @param amount The amount left to pay.
     */
    public void payment(Money amount) {
        balance = balance.subtract(amount);
        System.out.println("Payment: " + amount);
    }
}
