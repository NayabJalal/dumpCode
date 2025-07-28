package dsa;
import java.util.Scanner;

public class Weeks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1-7) for the day of the week: ");
        int day = sc.nextInt();
        sc.close();

//        switch (day) {
//            case 1 -> System.out.println("Sunday");
//            case 2 -> System.out.println("Monday");
//            case 3 -> System.out.println("Tuesday");
//            case 4 -> System.out.println("Wednesday");
//            case 5 -> System.out.println("Thursday");
//            case 6 -> System.out.println("Friday");
//            case 7 -> System.out.println("Saturday");
//            default -> System.out.println("Invalid input! Please enter a number between 1 and 7.");
//        }
//        System.out.println(switch (day) {
//            case 1 -> "Sunday";
//            case 2 -> "Monday";
//            case 3 -> "Tuesday";
//            case 4 -> "Wednesday";
//            case 5 -> "Thursday";
//            case 6 -> "Friday";
//            case 7 -> "Saturday";
//            default -> "Invalid input! Please enter a number between 1 and 7.";
//        });
        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekdays");
            case 6, 7 -> System.out.println("Weekends");
            default -> System.out.println("Invalid input! Please enter a number between 1 and 7.");
        }
}
}

