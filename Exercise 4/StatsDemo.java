
/**********************************************************************
* Name: Sarika
* Exercise 4: Rolling Dice and Stats
* Date: 9/15/2025
* Description
*  In this program we are going to read from a file given by the reader. The file should contain a list of numbers,
 * and reading though all of those numbers we will be able to calculate the mean and standard deviation of the 
 * numbers.
...
*********************************************************************/


import java.util.Scanner;
// TASK #3 Add the file I/O import statement here
import java.io.*;
/**
   This class reads numbers from a file, calculates the
   mean and standard deviation, and writes the results
   to a file.
*/

public class StatsDemo
{
   // TASK #3 Add the throws clause
   public static void main(String[] args) throws IOException
      {
      double sum = 0;      // The sum of the numbers
      int count = 0;       // The number of numbers added
      double mean = 0;     // The average of the numbers
      double stdDev = 0;   // The standard deviation
      double difference;   // The value and mean difference

      // Create an object of type Scanner
      Scanner keyboard = new Scanner (System.in);
      String filename;     // The user input file name

      // Prompt the user and read in the file name
      System.out.println("This program calculates " +
                         "statistics on a file " +
                         "containing a series of numbers");
      System.out.print("Enter the file name:  ");
      filename = keyboard.nextLine();

      // ADD LINES FOR TASK #4 HERE
      // Create a Scanner object passing it a File object
      // with the name of the file.
      Scanner inputFile = new Scanner(new File(filename));
      // Loop until you are at the end of the file
      while(inputFile.hasNext()){
         // Read a double value from the file
         // Add the value to sum
         sum = sum + Double.valueOf(inputFile.nextLine());
         // Increment the counter
         count++;
      }
      // After the loop finishes, close the input file
      inputFile.close();
      // Store the calculated mean in the mean variable
      mean = sum/count;

      // ADD LINES FOR TASK #5 HERE
      // Create a Scanner object passing it a File object
      // with the name of the file.
      Scanner inputFile2 = new Scanner(new File(filename));
      // Reinitialize sum to 0
      sum = 0;
      // Reinitialize count to 0
      count = 0;
      // Loop until you are at the end of the file
      while(inputFile2.hasNext()){
         // Read a double value from the file
         // subtract the mean from the value
         difference = (Double.valueOf(inputFile2.nextLine())-mean);
         // Add the square of the difference to the sum
         sum = sum + Math.pow(difference,2);
         // Increment the counter
         count++;
      }
      // After the loop finishes, close the input file
      inputFile2.close();
      // Store the calculated standard deviation in stdDev
      stdDev = Math.sqrt(sum/count);

      // ADD LINES FOR TASK #3 HERE
      // Create a PrintWriter object using "Results.txt"
      PrintWriter outputFile = new PrintWriter(new FileWriter("Results.txt"));
      outputFile.println("Mean: " + mean);
      outputFile.println("Standard Deviation: " + stdDev);
      // Print the results to the output file

      // Close the output file
      outputFile.close();
   }
}