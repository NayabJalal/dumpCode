package dsa;

import java.util.Scanner;

public class CaseCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);// in.next - next word, trim -remove the space, chatAt- char according to index
        System.out.println(ch);
        if(ch > 'a' && ch> 'z'){
            System.out.println(ch +" : is lower case");
        }
        else {
            System.out.println(ch +" : is Upper Case");
        }
    }
}
