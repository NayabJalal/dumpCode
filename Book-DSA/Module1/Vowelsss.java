package Module1;
/*
Write a short Java method that counts the number of vowels in a given character
 string.
*/
import java.util.Scanner;

public class Vowelsss {
    public static int countVowels(String input) {
        int count = 0;
        input = input.toLowerCase();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        int vowelCount = countVowels(input);
        System.out.println("The number of vowels in the string \"" + input + "\" is: " + vowelCount);
        sc.close();
    }
}
