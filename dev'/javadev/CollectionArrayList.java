package javadev;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionArrayList {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList();
        nums.add(6);
        nums.add(3);
        nums.add(7);
        nums.add(3);
        nums.add(5);
//        nums.add("3");//run time exception...and if we type cast to integer, we get compile time error
        System.out.println(nums);
        // one by one printing
        //no index for collection
        // nums is the object type...so all the value is objects...so we use generics
        for (int n : nums){
            System.out.println(n);
        }
//        for (Object n : nums) {
//            int num = (Integer)n;
//            System.out.println(num*2);
//        }
//        List supports index value, if u just want to add values and fetch the use collection
        System.out.println("The index: "+nums.get(2));
        System.out.println(nums.indexOf(3));
    }
}

