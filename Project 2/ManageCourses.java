/***************************************************************************
* Name: Sarika Deol
* Project 2: Manage a list of courses
* Date: 10/27/2025
* Description: Course class that encapsulates id, units and title for a course.
***************************************************************************/
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

//main program that reads/writes courses.txt and provides a text menu
public class ManageCourses {
    private static final String DATA_FILE = "courses.txt";

    public static void main(String[] args) throws IOException {
        //screate arraylist to hold course objects
        ArrayList<Course> courseList = new ArrayList<>();
        //prepare path to data file
        Path dataPath = Paths.get(DATA_FILE);

        //check if data file exists and load courses
        if (Files.exists(dataPath)) {
            loadFromFile(courseList, dataPath.toFile());
        } else {
            System.out.println("File '" + DATA_FILE + "' not found. Starting with an empty course list.");
        }

        //create scanner for reading user input from console
        Scanner scanner = new Scanner(System.in);
        //main menu loop runs until user chooses to exit
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter your option: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Please enter a choice.");
                continue;
            }
            //validate option is numeric
            int option;
            if (!input.matches("\\d+")) {
                System.out.println("Invalid option. Enter a number between 1 and 6.");
                continue;
            }
            option = Integer.parseInt(input);

            //handle selected option
            switch (option) {
                case 1:
                    //list all courses
                    listCourses(courseList);
                    break;
                case 2:
                    //add course interactively
                    addCourseInteractive(courseList, scanner);
                    break;
                case 3:
                    //search courses by title word
                    System.out.print("Enter the search word: ");
                    String word = scanner.nextLine();
                    searchCourseTitle(courseList, word);
                    break;
                case 4:
                    //list courses with units >= input value
                    System.out.print("Enter the number of unit: ");
                    String unitStr = scanner.nextLine();
                    if (!unitStr.trim().matches("\\d+")) {
                        System.out.println("Invalid unit. Please enter a positive integer.");
                        break;
                    }
                    int unitValue = Integer.parseInt(unitStr.trim());
                    searchCourseUnit(courseList, unitValue);
                    break;
                case 5:
                    //sort and display course list
                    sortCourseList(courseList);
                    System.out.println("Course Unit Title");
                    for (Course c : courseList) System.out.println(c.toString());
                    break;
                case 6:
                    //save courses to file and exit
                    writeToFile(courseList, dataPath.toFile());
                    System.out.println("Courses saved to '" + DATA_FILE + "'. Exiting.");
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option. Choose 1-6.");
            }
        }
        //close scanner before exiting
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Please choose 1 of the following options:");
        System.out.println("1. List all courses");
        System.out.println("2. Add a course");
        System.out.println("3. Search word: show all the courses that has the word in the course title (ask the user for the word)");
        System.out.println("4. List >= input-unit: show all the courses that has unit >= input-unit (ask the user for input)");
        System.out.println("5. Sort the course list and display");
        System.out.println("6. Exit");
    }

    //load courses from a text file into course list
    //open file read each non empty line split into id units and title
    private static void loadFromFile(ArrayList<Course> courseList, File file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                //format id units title with spaces
                String[] parts = line.split("\\s+", 3);
                if (parts.length >= 3) {
                    String id = parts[0];
                    //ensure units is numeric
                    if (!parts[1].matches("\\d+")) continue;
                    int units = Integer.parseInt(parts[1]);
                    String title = parts[2];
                    courseList.add(new Course(id, units, title));
                }
            }
        }
    }

    //write the current course list to file overwrite
    //iterate courses and write each as one line id units title
    private static void writeToFile(ArrayList<Course> courseList, File file) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Course c : courseList) {
                bw.write(c.toFileString());
                bw.newLine();
            }
        }
    }

    //print all courses or a message if empty
    //display header then each course using toString
    private static void listCourses(ArrayList<Course> courseList) {
        if (courseList.isEmpty()) {
            System.out.println("Your course list is empty.");
            return;
        }
        System.out.println("Your course list:");
        System.out.println("Course Unit Title");
        for (Course c : courseList) System.out.println(c.toString());
    }

    //interactive method to add a course using scanner input
    //prompt for id units title validate inputs and add new course
    private static void addCourseInteractive(ArrayList<Course> courseList, Scanner scanner) {
        System.out.print("Enter course ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Course ID cannot be empty. Course not added.");
            return;
        }
        System.out.print("Enter the number of units: ");
        String unitsStr = scanner.nextLine().trim();
        if (!unitsStr.matches("\\d+")) {
            System.out.println("Invalid unit. Course not added.");
            return;
        }
        int units = Integer.parseInt(unitsStr);
        if (units <= 0) {
            System.out.println("Units must be positive. Course not added.");
            return;
        }
        System.out.print("Enter the title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty. Course not added.");
            return;
        }
        courseList.add(new Course(id, units, title));
        System.out.println("Course added.");
    }

    //search and print courses that have unit >= unit value
    //print header then all courses matching the unit threshold
    public static void searchCourseUnit(ArrayList<Course> courseList, int unitValue) {
        if (unitValue <= 0) {
            System.out.println("Error: unit value must be > 0.");
            return;
        }
        boolean found = false;
        System.out.println("All courses that has unit >= " + unitValue + ":");
        System.out.println("Course Unit Title");
        for (Course c : courseList) {
            if (c.getUnits() >= unitValue) {
                System.out.println(c.toString());
                found = true;
            }
        }
        if (!found) System.out.println("(none)");
    }

    //search and print courses whose title contains target case insensitive
    //convert target to lower case and look for substring matches in titles
    public static void searchCourseTitle(ArrayList<Course> courseList, String target) {
        if (target == null || target.trim().isEmpty()) {
            System.out.println("Error: search target is empty or whitespace only.");
            return;
        }
        String t = target.trim().toLowerCase();
        boolean found = false;
        System.out.println("All courses that has '" + target + "' in title:");
        System.out.println("Course Unit Title");
        for (Course c : courseList) {
            if (c.getTitle().toLowerCase().contains(t)) {
                System.out.println(c.toString());
                found = true;
            }
        }
        if (!found) System.out.println("(none)");
    }

    //sort the course list in ascending order by number of units using selection sort
    //simple selection sort that swaps min element into position i
    public static void sortCourseList(ArrayList<Course> courseList) {
        int n = courseList.size();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (courseList.get(j).getUnits() < courseList.get(minIdx).getUnits()) {
                    minIdx = j;
                }
            }
            //swap
            if (minIdx != i) {
                Course tmp = courseList.get(i);
                courseList.set(i, courseList.get(minIdx));
                courseList.set(minIdx, tmp);
            }
        }
    }
}
