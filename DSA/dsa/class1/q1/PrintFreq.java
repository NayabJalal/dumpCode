package dsa.class1.q1;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class PrintFreq {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a String to count occurrence :");
        String n = in.nextLine();
        n=n.toUpperCase();
        int count = 1;
        for (int i = 0; i < n.length(); i++) {
            char ch = n.charAt(i);

            for (int j = i+1; j < n.length(); j++) {
                if(ch==n.charAt(j)){
                    count++;
                }
            }
        }
        System.out.println("The String :"+ n+ " and the character count repeating is: " + (count-1));
    }
}
