package search;

import java.util.Arrays;
import java.util.Scanner;

public class StringSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name : ");
        String name= sc.nextLine();
        System.out.println("You Entered :"+ Arrays.toString(name.toCharArray()));
        System.out.println("Enter a key to search");
        char target = sc.next().charAt(0);
        System.out.println(search2(name,target));
    }
    static boolean search(String str , char target){
        for (int i = 0; i < str.length(); i++) {
            if (target ==  str.charAt(i)){
                return true;
            }
        }
        return false;
    }


    static boolean search2(String str , char target){
        boolean found = false;
        for (char ch : str.toCharArray()){
            if(ch == target){
                System.out.println("Element '" + target + "' found!!!!!");
                found = true;
            }
        }if (!found) {
            System.out.println("Element '" + target + "' not found in \"" + str + "\".");
        }
        return found;
    }
}
