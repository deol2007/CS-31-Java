import java.util.Scanner;
/**
 * Sarika Deol
 * Project 3 - Train Station Simulaton
 * Date: 12/9/2025
 * Description: This program is simulation of a train station scheduling system. The
 * user can add arriving trains, process event ticks, and view the state of the
 * arrival queue, holding stack, departure queue, and event log.
 */
public class TrainStationSimulator {

    // FIFO queue for incoming trains
    private MyQueue<Train> arrivalQueue;
    // LIFO stack for holding trains
    private MyStack<Train> holdingStack;
    // FIFO queue for departing trains
    private MyQueue<Train> departureQueue;
    // linked list log of all events
    private MyLinkedList<String> log;

    private Scanner scanner;
    // track number of ticks processed
    private int tickCount = 0;

    /**
     * main method entry point for the simulator
     * creates a new simulator and runs the main loop
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        new TrainStationSimulator().run();
    }

    /**
     * constructs the simulator with all data structures initialized
     */
    public TrainStationSimulator() {
        arrivalQueue = new MyQueue<>();
        holdingStack = new MyStack<>();
        departureQueue = new MyQueue<>();
        log = new MyLinkedList<>();
        scanner = new Scanner(System.in);
    }

    //main simulation loop displays menu and processes user choices

    public void run() {

        System.out.println("================================");
        System.out.println("  TRAIN STATION SIMULATOR v1.0");
        System.out.println("================================\n");
        //run until user chooses to quit
        boolean done = false;
        //main loop
        while (!done) {
            //print options for user
            printMenu();
            //prompt for choice
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            System.out.println();
            //process choice
            switch (choice) {
                case "1":
                    addArrivingTrain();
                    break;
                case "2":
                    processTick();
                    break;
                case "3":
                    showArrivalQueue();
                    break;
                case "4":
                    showHoldingStack();
                    break;
                case "5":
                    showDepartureQueue();
                    break;
                case "6":
                    printLog();
                    break;
                case "7":
                    done = true;
                    break;
                default:
                    //if user enters invalid choice
                    System.out.println("Invalid choice. Please enter 1-7.\n");
            }
        }
        //we exited the loop
        System.out.println("\n================================");
        System.out.println("   Simulation ended. Goodbye!");
        System.out.println("================================");
        scanner.close();
    }

    //Displays the main menu options.
    private void printMenu() {
        System.out.println("--- MENU ---");
        System.out.println("1. Add arriving train");
        System.out.println("2. Process next event tick");
        System.out.println("3. Show arrival queue");
        System.out.println("4. Show holding stack");
        System.out.println("5. Show departure queue");
        System.out.println("6. Print daily log");
        System.out.println("7. Quit");
    }

    /**
     * Prompts user to add a new train to the arrival queue.
     * Collects: train ID, arrival time (int), and priority cargo status (y/n).
     */
    private void addArrivingTrain() {
        System.out.print("Enter train ID (e.g., T1, T2): ");
        String id = scanner.nextLine().trim();
        // if the ID is empty, reject it
        if (id.isEmpty()) {
            System.out.println("Error: Train ID cannot be empty.\n");
            return;
        }
        // prompt for arrival time and validate input
        System.out.print("Enter arrival time (integer, 0 or greater): ");
        int arrivalTime;
        //validate arrival time input
        try {
            arrivalTime = Integer.parseInt(scanner.nextLine().trim());
            if (arrivalTime < 0) {
                System.out.println("Error: Arrival time must be 0 or greater.\n");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Arrival time must be a valid integer.\n");
            return;
        }

        System.out.print("Does this train carry priority cargo? (y/n): ");
        String priorityInput = scanner.nextLine().trim().toLowerCase();
        boolean priorityCargo = priorityInput.equals("y") || priorityInput.equals("yes");

        // create the train and add to arrival queue
        Train newTrain = new Train(id, arrivalTime, priorityCargo);
        arrivalQueue.enqueue(newTrain);

        // log the arrival
        String logMessage = "Train " + id + " arrived (time=" + arrivalTime + 
                          ", priority=" + priorityCargo + ")";
        log.addLast(logMessage);

        System.out.println("✓ Train " + id + " added to arrival queue.");
        System.out.println("  " + newTrain + "\n");
    }

    /**
     * Processes one event tick in the simulation.
     * 1. If a train is in departure, it departs immediately
     * 2. If departure becomes empty, load the next train:
     *    a. Try holding stack first (LIFO)
     *    b. Otherwise try arrival queue (FIFO)
     * 3. If departure is busy and arrivals exist, move arrival to holding stack
     */
    private void processTick() {
        tickCount++;
        System.out.println("--- TICK #" + tickCount + " ---");

        // if departure queue is not empty, depart one train
        if (!departureQueue.isEmpty()) {
            Train departingTrain = departureQueue.dequeue();
            String logMessage = "Train " + departingTrain.getId() + " departed";
            log.addLast(logMessage);
            System.out.println("✓ Departed: " + departingTrain);
        }

        //if departure is now empty, try to load next train
        if (departureQueue.isEmpty()) {
            Train nextTrain = null;

            // prefer holding stack (LIFO)
            if (!holdingStack.isEmpty()) {
                nextTrain = holdingStack.pop();
                String logMessage = "Train " + nextTrain.getId() + 
                                  " moved from holding to departure";
                log.addLast(logMessage);
                System.out.println("✓ Loaded from holding: " + nextTrain);
            }
            // otherwise take from arrival queue (FIFO)
            else if (!arrivalQueue.isEmpty()) {
                nextTrain = arrivalQueue.dequeue();
                String logMessage = "Train " + nextTrain.getId() + 
                                  " moved from arrival to departure";
                log.addLast(logMessage);
                System.out.println("✓ Loaded from arrival: " + nextTrain);
            }

            // if we found a train, add it to departure
            if (nextTrain != null) {
                departureQueue.enqueue(nextTrain);
            } else {
                System.out.println("ℹ No trains to load (all queues empty)");
            }
        }

        // if departure is busy and arrivals exist, move to holding
        if (!departureQueue.isEmpty() && !arrivalQueue.isEmpty()) {
            Train arrivingTrain = arrivalQueue.dequeue();
            holdingStack.push(arrivingTrain);
            String logMessage = "Train " + arrivingTrain.getId() + " moved to holding";
            log.addLast(logMessage);
            System.out.println("✓ Moved to holding: " + arrivingTrain);
        }

        System.out.println();
    }

    /**
     * displays the current state of the arrival queue
     * shows all trains waiting to be processed (FIFO)
     */
    private void showArrivalQueue() {
        System.out.println("--- ARRIVAL QUEUE (FIFO) ---");
        if (arrivalQueue.isEmpty()) {
            System.out.println("(empty)");
        } else {
            System.out.println("Front to Rear:");
            System.out.println(arrivalQueue);
        }
        System.out.println("Size: " + arrivalQueue.size() + "\n");
    }

    /**
     * displays the current state of the holding stack
     * shows all trains on hold (LIFO, top to bottom)
     */
    private void showHoldingStack() {
        System.out.println("--- HOLDING TRACK STACK (LIFO) ---");
        if (holdingStack.isEmpty()) {
            System.out.println("(empty)");
        } else {
            System.out.println(holdingStack);
        }
        System.out.println("Size: " + holdingStack.size() + "\n");
    }

    /**
     * displays the current state of the departure queue.
     * shows all trains ready to depart (FIFO order)
     */
    private void showDepartureQueue() {
        System.out.println("--- DEPARTURE QUEUE (FIFO) ---");
        if (departureQueue.isEmpty()) {
            System.out.println("(empty)");
        } else {
            System.out.println("Front to Rear:");
            System.out.println(departureQueue);
        }
        System.out.println("Size: " + departureQueue.size() + "\n");
    }

    /**
     * displays the complete event log
     * shows all events that have occurred during the simulation in order
     */
    private void printLog() {
        System.out.println("--- DAILY EVENT LOG ---");
        if (log.isEmpty()) {
            System.out.println("(empty)");
        } else {
            System.out.println("Events in order:");
            System.out.println();
            log.printAll();
        }
        System.out.println("Total events logged: " + log.size() + "\n");
    }
}

