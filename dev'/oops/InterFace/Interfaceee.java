package oops.InterFace;

interface Animal2 {
    void makeSound();  // Abstract method (no body)
}

class Dog1 implements Animal2 {
    public void makeSound() {
        System.out.println("Bark!");
    }
}

public class Interfaceee {
    public static void main(String args[]) {
        Dog1 d = new Dog1();
        d.makeSound();  // Output: Bark!
    }
}
