package dsa;
import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {
        //swapp(10,30);
//    }
//    static void swapp(int a , int b){
//        int temp = a;
//        a= b;
//        b=temp;
//        System.out.println(a+" "+b);
        int arr[] = {1,8,9,10,15};
        change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change(int[] nums){
        nums[0]= 44;// if u make a change to the obj via ref variable, same obj will be changed.
        }
    }


