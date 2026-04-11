package oops.polyMorphism.compileTime;

//Normal Overloading---------
class Calculator {
    // Method to add two integers
    public int add(int n1, int n2) {
        return n1 + n2;
    }

    // Overloaded method to add three integers
    // Same name, different number of parameters
    public int add(int n1, int n2, int n3) {
        return n1 + n2 + n3;
    }
}

public class Demo {
    public static void main(String[] args) {
        Calculator obj = new Calculator();

        // The compiler knows exactly which method to call 
        // just by looking at the number of arguments.
        System.out.println(obj.add(5, 10));      // Calls the 2-parameter version
        System.out.println(obj.add(5, 10, 15));  // Calls the 3-parameter version
    }
}
