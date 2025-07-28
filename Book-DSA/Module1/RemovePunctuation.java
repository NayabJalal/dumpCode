package Module1;

import java.util.Scanner;

public class RemovePunctuation {
    public static String removePunctuation(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {
                continue; // Skip punctuation
            }
            result.append(ch);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        String result = removePunctuation(sentence);
        System.out.println("Sentence without punctuation: " + result);
        sc.close();
    }
}
/**
 * import java.util.Scanner;
 *
 * public class RemovePunctuationRegex {
 *     public static String removePunctuation(String s) {
 *         return s.replaceAll("[\\p{Punct}]", ""); // Regex to remove all punctuation
 *     }
 *
 *     public static void main(String[] args) {
 *         Scanner sc = new Scanner(System.in);
 *         System.out.println("Enter a sentence:");
 *         String sentence = sc.nextLine();
 *
 *         String result = removePunctuation(sentence);
 *         System.out.println("Sentence without punctuation: " + result);
 *         sc.close();
 *     }
 * }
 */
