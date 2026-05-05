/*********************************************************************
* Name: Sarika
* Exercise 4: Rolling Dice and Stats
* Date: 9/15/2025
* Description
*  In this program we are letting the user roll a pair of dice 10000 times
and are counting the number/type of doubles. For example, a pair of ones
is snake eyes, a pair of twos are twos, etc.
...
*********************************************************************/

import java.util.Random;   // Needed for the Random class

/**
   This class simulates rolling a pair of dice 10,000 times
   and counts the number of times doubles of are rolled for
   each different pair of doubles.
*/

public class DiceSimulation2
{
   public static void main(String[] args)
   {
      final int NUMBER = 10000;  // Number of dice rolls

      // A random number generator used in
      // simulating the rolling of dice
      Random generator = new Random();

      int die1Value;       // Value of the first die
      int die2Value;       // Value of the second die
      int count = 0;       // Total number of dice rolls
      int snakeEyes = 0;   // Number of snake eyes rolls
      int twos = 0;        // Number of double two rolls
      int threes = 0;      // Number of double three rolls
      int fours = 0;       // Number of double four rolls
      int fives = 0;       // Number of double five rolls
      int sixes = 0;       // Number of double six rolls

      // TASK #1 Enter your code for the algorithm here

      do {
         /*
         set the value of the dice to random numbers 1 to 6
         we need to give the .nextInt() function a range of
         1 to 7 because the function is not inclusive in the 
         upper range value */
         die1Value = generator.nextInt(1,7);
         die2Value = generator.nextInt(1,7);
         //we are only looking at doubles so die1 and die2 must have the same value
         if(die1Value == die2Value){
            //rolling double 1's is a "snake eyes"
            if(die1Value == 1){
               //increment the counter for snake eyes
               snakeEyes++;
            }
            //do we have two twos
            else if(die1Value == 2){
               //increment the counter for twos
               twos++;
            } 
            //do we have two threes
            else if(die1Value == 3){
               //increment the counter for threes
               threes++;
            } 
            //do we have two fours
            else if(die1Value == 4){
               //increment the counter for fours
               fours++;
            } 
            //do we have two fives
            else if(die1Value == 5){
               //increment the counter for fives
               fives++;
            } 
            //do we have two sixes
            else if(die1Value == 6){
               //increment the counter for sixes
               sixes++;
            }
         }
            count++;
      } while (count < NUMBER);
      

      // Display the results
      System.out.println ("You rolled snake eyes " +
                          snakeEyes + " out of " +
                          count + " rolls.");
      System.out.println ("You rolled double twos " +
                          twos + " out of " + count +
                          " rolls.");
      System.out.println ("You rolled double threes " +
                          threes + " out of " + count +
                          " rolls.");
      System.out.println ("You rolled double fours " +
                          fours + " out of " + count +
                          " rolls.");
      System.out.println ("You rolled double fives " +
                          fives + " out of " + count +
                          " rolls.");
      System.out.println ("You rolled double sixes " +
                          sixes + " out of " + count +
                          " rolls.");
   }
}