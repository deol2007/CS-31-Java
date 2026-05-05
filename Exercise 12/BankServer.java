import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


//Starts the RMI registry, creates a BankServiceImpl and binds it as 'bank'.

public class BankServer {
    public static void main(String[] args) {
        Registry registry = null;
        BankServiceImpl bank = null;
        try {
            //Create registry on port 1099
            registry = LocateRegistry.createRegistry(1099);

            //Create implementation and bind
            bank = new BankServiceImpl();
            registry.rebind("bank", bank);

            System.out.println("Bank server started. 'bank' bound in registry on port 1099.");
            System.out.println("Type 'exit' and press Enter to stop the server.");

            //Keep server running until user types 'exit'
            java.util.Scanner sc = new java.util.Scanner(System.in);
            while (true) {
                String line = sc.nextLine();
                if (line != null && line.trim().equalsIgnoreCase("exit")) {
                    break;
                }
            }
            sc.close();

            // clean up unbind and unexport
            try {
                if (registry != null) registry.unbind("bank");
            } catch (Exception ignore) {}
            try {
                if (bank != null) java.rmi.server.UnicastRemoteObject.unexportObject(bank, true);
            } catch (Exception ignore) {}

            System.out.println("Bank server stopped.");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
