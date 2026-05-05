/**
 * Sarika D
 * 12/18/2025
 * CalculatorServer - simple TCP calculator server.
 *
 * Listens on a fixed port for a single client connection. When a client
 * connects it reads lines from the client and performs the given arithmetic calculation
 */

import java.io.*;
import java.net.*;

public class CalculatorServer {
    private static final int PORT = 5000;

    /**
     * main server loop: open ServerSocket, accept one client, then read lines
     * and evaluate expressions until the client sends "quit" or disconnects
     */
    public static void main(String[] args) {
        System.out.println("CalculatorServer starting...");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server listening on port " + PORT);
            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                //send a short welcome and usage hint to the client
                out.println("Welcome to the Calculator Server!");
                out.println("Enter expressions like: 5 + 4 (or type 'quit')");

                String line;
                while ((line = in.readLine()) != null) {
                    //if client requested to quit, break
                    if (line.trim().equalsIgnoreCase("quit")) {
                        out.println("Goodbye!");
                        break;
                    }

                    //evaluate the expression and send back the result or an error
                    String result = evaluateExpression(line);
                    out.println(result);
                }
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    /**
     * Evaluate a single arithmetic expression represented as a string.
     *
     * Accepted format: <number> <operator> <number>
     * Returns a String containing either the numeric result (integer-style
     * formatting for whole numbers) or an error message starting with
     * "Error:" for invalid input or operations.
     */
    private static String evaluateExpression(String line) {
        if (line == null) return "Error: Invalid format";
        String trimmed = line.trim();
        if (trimmed.isEmpty()) return "Error: Invalid format";

        //split on whitespace
        // we expect exactly 3 tokens
        String[] tokens = trimmed.split("\\s+");
        if (tokens.length != 3) return "Error: Invalid format";

        double a, b;
        try {
            //Parse the two operands as doubles to allow non-integer input
            a = Double.parseDouble(tokens[0]);
            b = Double.parseDouble(tokens[2]);
        } catch (NumberFormatException e) {
            return "Error: Invalid format";
        }

        String op = tokens[1];
        double res;
        switch (op) {
            case "+":
                res = a + b;
                break;
            case "-":
                res = a - b;
                break;
            case "*":
                res = a * b;
                break;
            case "/":
                //division by zero should  throw an error
                if (b == 0.0) return "Error: Divide by zero";
                res = a / b;
                break;
            default:
                return "Error: Invalid operator";
        }

        // if it's an integer, show without decimal.
        if (res == Math.rint(res)) {
            long r = (long) Math.rint(res);
            return String.valueOf(r);
        } else {
            return String.valueOf(res);
        }
    }
}
