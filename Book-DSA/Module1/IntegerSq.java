package Module1;
/*
Write a short Java method that takes an integer n and returns the sum of the
 squares of all positive integers less than or equal to n.
*/
import java.util.Scanner;

public class IntegerSq {
    public static int sumofSQ(int n){
        int sum=0;
        while (n>0){
            sum = sum+(n*n);
            n--;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n :");
        int n = sc.nextInt();
        int result = sumofSQ(n);
        System.out.println("The result for value : "+ n +" = "+result);
    }
}
