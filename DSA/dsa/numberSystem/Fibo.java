package dsa.numberSystem;

import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a=0;
        int b = 1;
        int c=2;
        System.out.print("Enter the nth Number for fibo : ");
        int n = in.nextInt();
        while(c<=n){
            int temp =b;
            b = a+b;
            a=temp;
            c++;
        }
        System.out.println(b);
    }
}
