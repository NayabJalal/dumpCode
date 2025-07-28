package dsa.numberSystem;

import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Three Digit Number to Check if it is Armstrong or not: ");
        int nums = sc.nextInt();
        sc.close();

        if (fun(nums)) {
            System.out.println("The provided number: " + nums + " is an Armstrong number.");
        } else {
            System.out.println("The provided number: " + nums + " is not an Armstrong number.");
        }
    }

    static boolean fun(int nums) {
        int dig = 0, ans = 0;
        int temp = nums;  // Store original number

        // Count number of digits
        while (temp != 0) {
            temp /= 10;
            dig++;
        }

        temp = nums;  // Reset temp to original number

        // Calculate Armstrong sum
        while (temp != 0) {
            int rem = temp % 10;
            ans += Math.pow(rem, dig);
            temp /= 10;
        }

        return (ans == nums);  // Compare with the original number
    }
}
