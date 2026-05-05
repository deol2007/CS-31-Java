import java.util.Scanner; // Needed for the Scanner class
/**
This class demonstrates the Television class.
*/

public class TelevisionDemo
{
    public static void main(String[] args)
    {
        // Create a Scanner object to read from the keyboard
        Scanner keyboard = new Scanner (System.in);
        // Declare variables
        int station; // The user's channel choice
        // Declare and instantiate a television object
        Television bigScreen = new Television("Toshiba", 55);
        // Turn the power on
        bigScreen.power();
        // Display the state of the television
        System.out.println("A " +
        bigScreen.getScreenSize() +
        " inch " +
        bigScreen.getManufacturer() +
        " has been turned on.");
        // Prompt the user for input and store into station
        System.out.print("What channel do you want? ");
        station = keyboard.nextInt();
        // Change the channel on the television
        bigScreen.setChannel(station);
        // Increase the volume of the television
        bigScreen.increaseVolume();
        // Display the the current channel and
        // volume of the television
        System.out.println("Channel: " +
        bigScreen.getChannel() +
        " Volume: " +
        bigScreen.getVolume());
        System.out.println("Too loud! Lowering the volume.");
        // Decrease the volume of the television
        bigScreen.decreaseVolume();
        bigScreen.decreaseVolume();
        bigScreen.decreaseVolume();
        bigScreen.decreaseVolume();
        bigScreen.decreaseVolume();
        bigScreen.decreaseVolume();
        // Display the the current channel and
        // volume of the television
        System.out.println("Channel: " +
        bigScreen.getChannel() +
        " Volume: " +
        bigScreen.getVolume());
        System.out.println(); // For a blank line

        // HERE IS WHERE YOU DO TASK #5
        //create a television object called "portable"
        Television portable = new Television("Sharp", 19);
        //turn the power on for our object
        portable.power();
        //print the size and manufacturer of the object
        System.out.println("A " + portable.getScreenSize() + " inch " + portable.getManufacturer() + " has been turned on.");
        //ask the user what channel they want
        System.out.print("What channel do you want? ");
        //read the user's answer
        station = keyboard.nextInt();
        //set the channel for our object to what the user gave us
        portable.setChannel(station);
        //decrease the volume twice
        portable.decreaseVolume();
        portable.decreaseVolume();
        //print the new channel and volume of our object
        System.out.println("Channel: " + portable.getChannel() + " Volume: " + portable.getVolume());

    }
}
