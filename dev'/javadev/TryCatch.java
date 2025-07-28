package javadev;

public class TryCatch {
    public static void main(String[] args) {
        int i = 2;
        int j = 0;
        String str = null;
        int nums[] = new int[5];

        try{
            j=18/i;
            System.out.println(str.length());
            System.out.println(nums[1]);
            System.out.println(nums[5]);
//        } catch (ArithmeticException e) { // extends runtimeexception extends exception extends throwable class
//            System.out.println("Cannot divide by zero---------");
//        }
//        catch (ArrayIndexOutOfBoundsException a){
//            System.out.println("Out of bound in Array......Try again");
        } catch (Exception e) { // parent catch....should be at the bottom otherwise error(unreachable)
            System.out.println("Something Went Wrong...." + e);
        }
        System.out.println(j);
        System.out.println("Bye Bye");
    }
}
