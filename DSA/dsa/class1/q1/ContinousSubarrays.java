package dsa.class1.q1;

import java.util.Arrays;
import java.util.Scanner;

public class ContinousSubarrays {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array :");
        int size = sc.nextInt();
        int product =1;
        int a[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.println("Enter element " + (i + 1) + " :");
            a[i] = sc.nextInt();
        }
        int prefix =1,suffix =1;
            int maxp =Integer.MIN_VALUE;
            for (int j = 0; j < size; j++) {
                prefix = prefix*a[j];
                maxp = Math.max(maxp,prefix);
                if(prefix==0){
                    prefix =1;
                }
            }
            for (int j = size-1; j >=0; j--) {
                suffix = suffix*a[j];
                maxp = Math.max(maxp,suffix);
                if(suffix==0){
                    suffix =1;
                }
            }
            System.out.println("The largest product for the array :"+ Arrays.toString(a) +" is: "+ maxp);

    }
}
