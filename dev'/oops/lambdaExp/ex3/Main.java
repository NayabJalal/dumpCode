package oops.lambdaExp.ex3;

//Lambda with one Parameters--------
public class Main {
    public static void main(String[] args) {
        Calculate calc = x -> x * x;
        System.out.println(calc.calc(6));
    }
}
