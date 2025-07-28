package dsa;

import java.util.Arrays;
import java.util.Scanner;

public class Arrayss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many arrays?");
        int n= sc.nextInt();
        int arr[] =new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter ur arrays element for index position :"+i);
            arr[i]= sc.nextInt();
        }
        System.out.println("ur arrays are : "+ Arrays.toString(arr));
    }
}
