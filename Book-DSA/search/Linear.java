package search;

import java.util.Arrays;
import java.util.Scanner;

public class Linear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = new int[5];
        System.out.println("Enter arrays elements :➡");
        for (int i = 0; i < 5; i++) {
            System.out.print(" Element " + (i + 1) + ":➡ ");
            arr[i]= sc.nextInt();
        }
        System.out.println("You entered : "+ Arrays.toString(arr));
        System.out.println("Enter an element to search in this particular array :➡ ");
//        System.out.println(arr.length);
        int n = sc.nextInt();
        boolean key = false;
        for (int i = 0; i < arr.length; i++) {
            if (n == arr[i]) {
                System.out.println("Element founded at :➡ " + i + " position");
                key= true;
            }
        }
        if (key!=true){
            System.out.println("The element not found...LMAO....try again!!!!!!!!");
        }
    }
}

//public class Linear {
//    public static void main(String[] args) throws InterruptedException {
//        Scanner sc = new Scanner(System.in);
//
//        printWithTypingEffect("🔹 Enter array elements: ");
//
//        int[] arr = new int[5];
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print("➡ Element " + (i + 1) + ": ");
//            arr[i] = sc.nextInt();
//        }
//
//        printWithTypingEffect("\n✅ You entered: " + Arrays.toString(arr));
//
//        printWithTypingEffect("\n🔍 Enter an element to search in this array: ");
//        int n = sc.nextInt();
//
//        printLoadingBar();  // Loading Bar Animation
//
//        boolean found = false;
//        for (int i = 0; i < arr.length; i++) {
//            if (n == arr[i]) {
//                printWithTypingEffect("\n🎉 ✅ Element found at index: " + i);
//                found = true;
//                break;
//            }
//        }
//
//        if (!found) {
//            printWithTypingEffect("\n❌ The element was not found.");
//        }
//
//        sc.close();
//    }
//
//    // Simulate typing effect
//    public static void printWithTypingEffect(String message) throws InterruptedException {
//        for (char c : message.toCharArray()) {
//            System.out.print(c);
//            Thread.sleep(50); // Delay for animation effect
//        }
//        System.out.println();
//    }
//
//    // Cool Loading Bar Animation
//    public static void printLoadingBar() throws InterruptedException {
//        System.out.print("\n🔄 Searching: [");
//        for (int i = 0; i < 10; i++) {
//            System.out.print("■");
//            Thread.sleep(300); // Delay for animation
//        }
//        System.out.println("] ✅ Done!");
//    }
//}


