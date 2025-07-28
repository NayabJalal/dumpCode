package javadev;

import java.lang.Override;
import java.util.*;

public class Comparaator {
    public static void main(String[] args) {

        Comparator<Integer> obj = new Comparator<Integer>() {
            @Override
            public int compare(Integer i, Integer j) {
                if(i%10 > j%10)// to sort the array for one's digit
                    return 1;
                else
                    return -1;
            }
        };

//        Comparator<Integer> obj = (i, j) -> {
//            if(i%10 > j%10)// to sort the array for one's digit
//                return 1;
//            else
//                return -1;
//        };

        List<Integer> nums = new ArrayList<>();
        nums.add(49);
        nums.add(27);
        nums.add(92);
        nums.add(71);
//        System.out.println(nums);

        Collections.sort(nums, obj);
        System.out.println(nums);
    }
}


