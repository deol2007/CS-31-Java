import java.util.Scanner;

public class Average {
    private int[] data;
    private double mean;

    public Average() {
        // Initialize array with size 5
        data = new int[5];
        //create scanner object to read input
        Scanner scanner = new Scanner(System.in);
            // Input scores from user
        for (int i = 0; i < data.length; i++) {
            System.out.print("Enter score number " + (i + 1) + ": ");
            // read input and store in array
            data[i] = scanner.nextInt();
        }

        // Call methods to sort and calculate mean
        selectionSort();
        calculateMean();
    }

    public void calculateMean() {
        //initialize total
        int total = 0;
        
        // Calculate sum of all scores
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }

        // Calculate mean and store
        mean = (double) total / data.length;
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("Scores in descending order:\n");
        
        for (int i = 0; i < data.length; i++) {
            // append each score
            result.append(data[i]);
            //if not at the last element, append a comma and space
            if (i < data.length - 1) {
                result.append(", ");
            }
        }
        
        // Append mean
        result.append("\nMean: ").append(String.format("%.2f", mean));

        //return string with all values 
        return result.toString();
    }

    public void selectionSort() {
        // selection sort for descending order
        for (int i = 0; i < data.length - 1; i++) {
            //i is the current index being sorted
            //don't want to go past it
            int maxIndex = i;
            
            // Find the maximum element in unsorted portion
            for (int j = i + 1; j < data.length; j++) {
                //if current element is greater than current element
                if (data[j] > data[maxIndex]) {
                    //set new max index
                    maxIndex = j;
                }
            }

            // Swap the maximum element with the first element of unsorted portion
            if (maxIndex != i) {
                //store current value in temporary variable
                int temp = data[i];
                //assign current to max
                data[i] = data[maxIndex];
                //assign max to current value
                data[maxIndex] = temp;
            }
        }
    }
}