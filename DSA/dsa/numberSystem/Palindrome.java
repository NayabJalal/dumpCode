package dsa.numberSystem;
//
//import java.util.Scanner;
//
//public class Palindrome {
//    public static boolean main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number to check!!!!");
//        int num = sc.nextInt();
//        int count = 0;
//        int ans = 0;
//        while (num > 0) {
//            int rem = num % 10;
//            num = num / 10;
//            ans = ans * 10 + rem;
//            if (num == ans) {
//                count++;
//            }
//        }
//        if (count <= 1) {
//            return true;
//        }
//        return false;
//    }
//}
//
/*
public class Palindrome {
public static boolean main(String[] args) {
if(x<0){
return false;
}
int temp=x;
int ans=0;

while(x>=1){
int rem=x%10;
ans = ans *10+rem;
x/=10;

return ans==temp;
}
 leetcode:
 */
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int x = sc.nextInt();  // Take user input

        if (isPalindrome(x)) {
            System.out.println(x + " is a palindrome.");
        } else {
            System.out.println(x + " is not a palindrome.");
        }

        sc.close();
    }

    public static boolean isPalindrome(int x) {
        if (x < 0) {
            return false; // Negative numbers are not palindromes
        }

        int temp = x;
        int ans = 0;

        while (x > 0) {
            int rem = x % 10;
            ans = ans * 10 + rem;
            x /= 10;
        }

        return ans == temp; // Compare reversed number with the original
    }
}
