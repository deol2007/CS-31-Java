import java.util.Scanner;
import java.io.*;
/**
This program creates a list of songs for a CD
by reading from a file.
*/
public class CompactDisc
{
    public static void main(String[] args)throws IOException
    {
        Scanner input = new Scanner(new File("Classics.txt"));
        String title;
        String artist;
        // an array of Song objects with a size of 6
        Song[] cd = new Song[6];
        
        for (int i = 0; i < cd.length; i++)
        {
            title = input.nextLine();
            artist = input.nextLine();
            // new Song object and stored in the array
            cd[i] = new Song(title, artist);
        }
        System.out.println("Contents of Classics:");
        for (int i = 0; i < cd.length; i++)
        {
            // Print each song in the array
            System.out.print(cd[i]);
        }
    }
}