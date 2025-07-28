package dsa.numberSystem;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number to check whether it is prime or not: ");
        int n = in.nextInt();
        in.close();  // Close scanner to prevent resource leak

        if (n <= 1) {
            System.out.println("Neither Prime nor Composite");
            return;  // Exit early
        }

        int c = 2;
        while (c * c <= n) {  // Corrected condition
            if (n % c == 0) {  // If divisible, it's not prime
                System.out.println("Not Prime");
                return;  // Exit after determining non-prime
            }
            c++;  // Increment c properly
        }

        System.out.println("Prime");  // If loop completes, the number is prime
    }
}