package javadev;

public class Test {
    public static void main(String[] args) {
        int num = -1234;
        int reversed = reverseNumber(num);
        System.out.println("Reversed number is: " + reversed);
    }

    public static int reverseNumber(int num) {
        int reversed = 0;
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }
        return reversed;
    }
}