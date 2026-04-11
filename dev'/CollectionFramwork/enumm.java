package CollectionFramwork;
// An enum (enumeration) is a special data type in Java that represents a fixed set of constants.
// It is used when you have a variable that should only take a limited set of values.

enum Status{
    Running, Failed, Pending, Success;
}

public class enumm {
    public static void main(String[] args) {
        int i = 5;
//        Status s = Status.Running;
//        System.out.println(s+"...");
        // to print all the status
        Status[] ss = Status.values();

        for (Status s1 : ss){
            System.out.println(s1 + " : " + s1.ordinal());
            // ordinal- to print the array value for status
        }
    }
}

