package javadev;

abstract class Animal {
    abstract void makeSound();  // Abstract method (no body)

    void sleep() {   // Non-abstract method (has body)
        System.out.println("Sleeping...");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Bark!");
    }
}

public class Main {
    public static void main(String args[]) {
        Dog d = new Dog();
        d.makeSound();  // Output: Bark!
        d.sleep();      // Output: Sleeping...
    }
}
