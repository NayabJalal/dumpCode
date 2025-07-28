package dsa;

import javax.crypto.spec.PSource;
import java.util.Scanner;

public class Greet {
    public static void main(String[] args) {
////        int a = sum2(13,16);
////        System.out.println(a);
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your name :");
//        String name = sc.nextLine();
////        String personalised = mygreet(name);
////        System.out.println(personalised);
//
//        mygreet(name);   // the name is not changed now because now it is pointing to the same name....line25
//        System.out.println(name);
//
//        // when name is referred the value is passed in name(eg Md Nayab)
//        // naam will have copy of name(Md Nayab), which will point to same object
//    }
//
//     static String mygreet(String naam) {
//        String message = "Hello " + naam;
//        return message;
//         //naam = "SHAAD AL AMIN"; // previosly naam was pointing to Md Nayab, now it is pointing to Shaad, so u idiot printed name though it is printing Md Nayab
//         // not changing, creating a new obj
//         //return naam;
//         // the name is changed or updated? But WHy?
////         Instead of modifying "Md Nayab", Java creates a new String object "SHAAD AL AMIN".
////         naam now points to the new object, but in main() name still points to "Md Nayab".
//         // only pass by value, no pass by reference----- marra jaigaaaaaaa
//    }

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Name : ");
        String name = sc.nextLine();

        String personalized = myGreet(name);
        System.out.println(personalized);
    }
    static String myGreet(String naam){
        String message = "Hello "+naam;
        return message;
    }

    static int sum2(int a, int b){
        int sum = a+b;
        return sum;
    }
}
