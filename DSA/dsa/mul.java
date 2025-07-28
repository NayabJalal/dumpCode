package dsa;

import java.util.Scanner;

public class mul {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for multiplication table:");
        int n = sc.nextInt();
        System.out.println("the Multiplication table for the number for "+ n +" is :");
        for (int i = 1; i <=10; i++) {
            System.out.println(n+"X"+i+"="+n*i);
        }
    }
}
