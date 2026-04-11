package oops.lambdaExp.ex2;

//Lambda With no parameters--------
public class Main {
    public static void main(String[] args) {
        Print p = () -> System.out.println("Hello World");
        p.sayHello();
    }
}
