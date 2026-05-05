import java.io.*;
import java.net.*;

/**
 * Sarika D
 * 12/18/2025
 * CalculatorClient - simple TCP calculator client.
 * 
 * Connects to the server, reads user input from stdin,
 * sends expressions to the server, and prints the server's responses.
 */

public class CalculatorClient {
    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        System.out.println("Connecting to calculator server...");
        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader userIn = new BufferedReader(new InputStreamReader(System.in))) {

            //server sends an initial welcome + usage hint
            //read and print them
            for (int i = 0; i < 2; i++) {
                String welcome = serverIn.readLine();
                if (welcome == null) break;
                System.out.println(welcome);
            }

            String input;
            while (true) {
                //prompt the user and read a line from stdin
                System.out.print("Enter expression: ");
                input = userIn.readLine();
                //end of file on stdin
                if (input == null) break; 

                //send the user's line to the server and wait for a single line reply
                out.println(input);
                String response = serverIn.readLine();
                if (response == null) {
                    //server closed the connection
                    System.out.println("(connection closed by server)");
                    break;
                }

                //if the user asked to quit, server will send "Goodbye!"and then exit the client loop
                if (input.trim().equalsIgnoreCase("quit")) {
                    System.out.println(response);
                    System.out.println("Goodbye!");
                    break;
                } else {
                    //otherwise 
                    //print server's result prefixed with "Result:"
                    System.out.println("Result: " + response);
                }
            }

        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
