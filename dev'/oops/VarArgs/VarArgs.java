package oops.VarArgs;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(5,1,456,2234,15,513,56);
        fun(0,1,3,2);
        //Ambiguity

    }
    static void fun(int...a){
//        for (int num : a) {
//            System.out.print(num + " ");
//        }
//        System.out.println();
        System.out.println(Arrays.toString(a));
    }
}
class VarargsExample {
    static void greet(String message, String... names) {
        System.out.println(message);
        for (String name : names) {
            System.out.println("Hello, " + name);
        }
    }

    public static void main(String[] args) {
        greet("Welcome!", "Alice", "Bob", "Charlie");
        greet("Good Morning!", "David");
        greet("Hi!"); // No names passed
    }
}
