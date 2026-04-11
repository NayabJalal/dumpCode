package oops.thisAndSuper;

class Abc extends Object{
    public Abc(){
        super();
        System.out.println(" In javadev.A ");
    }
    public Abc(int n){
        super();
        System.out.println(" In javadev.A (int) ");
    }
}
class Bc extends Abc{
    public Bc(){
        super();
        System.out.println(" In javadev.OverRide.B ");
    }
    public Bc(int n){
        this();
        System.out.println(" In javadev.OverRide.B (int) ");
    }
}

public class ThisandSuper {
    public static void main(String[] args) {
        Bc obj = new Bc(5);
    }
}
