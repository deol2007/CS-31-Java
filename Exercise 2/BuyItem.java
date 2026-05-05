import java.util.Scanner;
public class BuyItem{
    public static void main(String[] args) {
        double totalPrice = 0;
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to the store!");
        System.out.print("Enter the item name: ");
        String itemName = keyboard.nextLine();
        
        System.out.print("Enter the quantity: ");
        int quantity = keyboard.nextInt();
        
        System.out.print("Enter the price of the item: ");
        int price = keyboard.nextInt();
        
        totalPrice = quantity * price + (quantity * price * 0.095);
        System.out.printf("\nUnit Price: $" + price + "\n");
        System.out.printf("Quantity: " + quantity + "\n");
        System.out.printf("Total Price before tax: $" + (quantity * price) + "\n");
        System.out.printf("Tax: $" + (quantity * price * 0.095) + "\n");
        System.out.printf("Total Price: $" + totalPrice + "\n");
    }
}