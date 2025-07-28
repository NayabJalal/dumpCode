package dsa;

import java.util.Scanner;
public class Until_x {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Enter a number (or 'x' to exit): ");
            input = sc.next(); // Read as a string

            if (input.equalsIgnoreCase("x")) { // Check if input is 'x' (case insensitive)
                System.out.println("You pressed 'x', so the program is done... Thanks!");
                break; // Exit the loop
            }

            try {
                int n = Integer.parseInt(input); // Convert input to an integer
                System.out.println("You entered: " + n);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number or 'x' to exit.");
            }
        }

        sc.close(); // Close the scanner
    }
}
