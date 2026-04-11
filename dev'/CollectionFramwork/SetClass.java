package CollectionFramwork;

import java.util.*;

public class SetClass {
    public static void main(String[] args) {
        Collection<Integer> nums = new TreeSet<>();
        nums.add(9);
        nums.add(2);
        nums.add(100);
        nums.add(8);
        nums.add(99);
//        for (int n : nums){
//
//            System.out.println(n);//no repeated values and not sorted and also do not have index value
//            //Tree set - to sort
//            //HashSet for no unique value
//        }
        Iterator<Integer> values = nums.iterator();
        while (values.hasNext()){
            System.out.println(values.next());
        }
    }
}

