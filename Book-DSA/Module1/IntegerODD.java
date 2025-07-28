package Module1;

import java.util.Scanner;

/*
Write a short Java method that takes an integer n and returns the sum of all the
 odd positive integers less than or equal to n.
 */
public class IntegerODD {
    public static int odd(int n){
        int sum=0;
        while (n>0){
            if (n%2!=0){
                sum = sum +n;
            }
            n--;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n :");
        int n = sc.nextInt();
        int result = odd(n);
        System.out.println("The result for value : "+ n +" = "+result);
    }
}
