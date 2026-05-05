import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementation of the BankService remote interface
 * Methods are synchronized and have edge cases handled
 */

public class BankServiceImpl extends UnicastRemoteObject implements BankService {
    private double balance;

    public BankServiceImpl() throws RemoteException {
        super();
        this.balance = 0.0;
    }

    @Override
    public synchronized double getBalance() throws RemoteException {
        return balance;
    }

    @Override
    public synchronized void deposit(double amount) throws RemoteException {
        if (amount <= 0) {
            throw new RemoteException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    @Override
    public synchronized boolean withdraw(double amount) throws RemoteException {
        if (amount <= 0) {
            throw new RemoteException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            return false; // insufficient funds
        }
        balance -= amount;
        return true;
    }
}
