package dsa.class1.q1;

import java.util.Scanner;
import java.util.Stack;

public class CheckBracket {
    public static boolean isValid(String str) {
        //String str = "()[]{}";
        Stack<Character> st = new Stack<>();
        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                st.push(ch);
            }
            else {
                if (st.empty()) {
                    return false;
                }
                if ((ch == ')' && st.peek() != '(')
                        || (ch == '}' && st.peek() != '{')
                        || (ch == ']' && st.peek() != '[')) {
                            return false;
                }
                st.pop();
            }
        }
        if(st.empty()){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the brackets to check: ");
        String str = sc.next();
        isValid(str);
        if(isValid(str)){
            System.out.println("The String is Valid");
        }
        else {
            System.out.println("The String is inValid");
        }
    }
}

