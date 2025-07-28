package Module1;
/*
* Q1.) Write a short Java method, inputAllBaseTypes, that inputs a different value of
 each base type from the standard input device and prints it back to the standard
 output device.
*/
import java.util.Scanner;

public class BaseType {

    public static void inputAllBaseTypes() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter byte value: ");
        byte b = scanner.nextByte();

        System.out.print("Enter short value: ");
        short s = scanner.nextShort();

        System.out.print("Enter int value: ");
        int i = scanner.nextInt();

        System.out.print("Enter long value: ");
        long l = scanner.nextLong();

        System.out.print("Enter float value: ");
        float f = scanner.nextFloat();

        System.out.print("Enter double value: ");
        double d = scanner.nextDouble();

        System.out.print("Enter char value: ");
        char c = scanner.next().charAt(0);

        System.out.print("Enter boolean value: ");
        boolean bool = scanner.nextBoolean();

        // Output all values
        System.out.println("\nYou entered:");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);

        scanner.close();
    }

    public static void main(String[] args) {
        inputAllBaseTypes();
    }
}

/*
Q2.)Suppose that we create an array A of GameEntry objects, which has an integer
scores field, and we clone A and store the result in an array B. If we then immediately
set A\[4].score equal to 550, what is the score value of the GameEntry
object referenced by B\[4]? -----
ANSWER - Same...because the reference is same.
*/

/*
Q3.)Write a short Java method, isMultiple, that takes two long values, n and m, and
returns true if and only if n is a multiple of m, that is, n = mi for some integer i.
*/
///public static boolean isMultiple(long n, long m) {
///        if (m == 0) {
///            return false; // avoid division by zero
///        }
///       return n % m == 0;
///    }

/*
 Write a short Java method, isEven, that takes an int i and returns true if and only
 if (i) is even. Your method cannot use the multiplication, modulus, or division
 operators, however.
ANSWER -  return (i & 1) == 0;\
 */
///✅ Explanation:
///(i & 1) checks the least significant bit:
///If it's 0, the number is even.
///If it's 1, the number is odd.
///Works for both positive and negative integers.






