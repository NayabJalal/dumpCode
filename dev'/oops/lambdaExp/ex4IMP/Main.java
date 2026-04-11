package oops.lambdaExp.ex4IMP;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5,6,2,7);

        list.forEach(n -> System.out.println(n));
        //list.forEach(System.out::println); --Stream Api
    }
}
