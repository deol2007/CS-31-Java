/*
** Sarika Deol
** 12/17/2025
** Exercise 12 Bank Service
** In this lab we created a "RMI" bank service and allows clients to deposit, withdraw, and check their balance.
*/
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;


//Simple interactive client for the BankService handles edge cases and invalid input
public class BankClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BankService bank = (BankService) registry.lookup("bank");

            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("\n1. Show balance\n2. Deposit\n3. Withdraw\n4. Exit");
                System.out.print("Choose: ");
                String choice = sc.nextLine().trim();

                if (choice.equals("1")) {
                    double bal = bank.getBalance();
                    System.out.printf("Balance: $%.2f\n", bal);
                } else if (choice.equals("2")) {
                    System.out.print("Enter deposit amount: ");
                    String s = sc.nextLine().trim();
                    try {
                        double amt = Double.parseDouble(s);
                        if (amt <= 0) {
                            System.out.println("Amount must be positive.");
                            continue;
                        }
                        bank.deposit(amt);
                        System.out.printf("Deposited $%.2f\n", amt);
                    } catch (NumberFormatException nfe) {
                        System.out.println("Invalid number.");
                    } catch (Exception e) {
                        System.out.println("Deposit failed: " + e.getMessage());
                    }
                } else if (choice.equals("3")) {
                    System.out.print("Enter withdrawal amount: ");
                    String s = sc.nextLine().trim();
                    try {
                        double amt = Double.parseDouble(s);
                        if (amt <= 0) {
                            System.out.println("Amount must be positive.");
                            continue;
                        }
                        boolean ok = bank.withdraw(amt);
                        if (ok) System.out.printf("Withdrew $%.2f\n", amt);
                        else System.out.println("Insufficient funds.");
                    } catch (NumberFormatException nfe) {
                        System.out.println("Invalid number.");
                    } catch (Exception e) {
                        System.out.println("Withdraw failed: " + e.getMessage());
                    }
                } else if (choice.equals("4")) {
                    System.out.println("Goodbye.");
                    break;
                } else {
                    System.out.println("Invalid option.");
                }
            }

            sc.close();
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
