import java.util.Arrays;
import java.util.Scanner;

public class evenINArray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of arrays: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the arrays for certain range :");
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println("Your entered array : "+ Arrays.toString(arr));
        int temp, result;
        int count = 0;
        for (int j = 0; j <arr.length; j++) {
            temp=arr[j];
            result = String.valueOf(temp).length();
            if(result%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
