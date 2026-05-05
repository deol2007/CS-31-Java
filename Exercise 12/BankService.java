import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface for a simple bank service.
public interface BankService extends Remote {
    double getBalance() throws RemoteException;
    void deposit(double amount) throws RemoteException;
    boolean withdraw(double amount) throws RemoteException;
}
