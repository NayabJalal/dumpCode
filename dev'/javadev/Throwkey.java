package javadev;

public class Throwkey {
    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        } else {
            System.out.println("You are eligible!");
        }
    }

    public static void main(String[] args) {
        checkAge(19);  // This will throw an exception
    }
}
