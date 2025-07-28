package javadev;

import java.lang.Override;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamAPI {
    public static void main(String[] args) {
///        List<Integer> numbs = new ArrayList<>();....to print
        List<Integer> nums = Arrays.asList(7,30,1,4,87);
        // sum of even numbs;
///        int sum =0;
///       for (int n : nums){
///            if (n%2==0){
///                n =n*2;
///                sum= sum + n;
///            }
///        }
/// System.out.println(sum);
///        for (int i = 0; i < nums.size(); i++) {
///           System.out.println(nums.get(i));
///        }
//        nums.forEach(n -> System.out.println(n)); - to print using lambda exp
//        to print using Consumer(foreach) Functional Interface and how did above lambda exp is written-----
//        Consumer<Integer> con = new Consumer<Integer>() {
//            @Override
//            public void accept(Integer n) {
//                System.out.println(n);
//            }
//        };// use lambda exp in it:---
        nums.forEach(n -> System.out.println(n));
        // the above for line no.14 int Stream----->>
//        Stream<Integer> s1 = nums.stream();
//        Stream<Integer> s2 = s1.filter(n -> n%2==0);// to filter even and odd
//        Stream <Integer> s3 = s2.map(n-> n*2);// to double the filtered output - 8and 60
//        int result = s3.reduce(0,(a,b) -> a+b);

        // Or it can also be written as--->>>>>>>>>>

        int result = nums.stream()
                .filter(n-> n % 2==0)
                .map(n-> n*2)
                .reduce(0,(a,b) -> a+b);
        System.out.println(result);



        //s1.forEach(n -> System.out.println(n));// print nums
        //s1.forEach(n -> System.out.println(n));// error, cant be print 2 times, only can be updated and print once
        //s2.forEach(n -> System.out.println(n));//print even nos only from the ArrayList
        //s3.forEach(n -> System.out.println(n));//print double of s2
        //System.out.println(result);// prints sum of s3 (res = a+b(60+8=68);)


        Predicate<Integer> p =new Predicate<Integer>() {
            @Override
            public boolean test(Integer n) {
                if (n % 2 == 0)
                    return true;
                return false;
            }
        };

        // To sort the values
//        Stream<Integer> numss = nums.stream()
//                .filter(n-> n % 2==0)
//                .sorted();
//        numss.forEach(n-> System.out.println(n));

        // To sort the values using multithread
        Stream<Integer> numss = nums.parallelStream()
                .filter(n-> n % 2==0)
                .sorted();
        numss.forEach(n-> System.out.println(n));
        // it cant be done as sorted() requires every elements not the filtered ones....
        // but filter can be done using parallelStream in here.

    }
}
