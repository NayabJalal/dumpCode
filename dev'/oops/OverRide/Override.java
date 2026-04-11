package oops.OverRide;

class HEHE {
    public void show(){
        System.out.println("in javadev.A Show");
    }
    public void confi(){
        System.out.println("in javadev.A confi");
    }
}
class B extends HEHE {
    public void show(){
        System.out.println("in javadev.OverRide.B show");
    }
}
public class Override {
    public static void main(String[] args) {
        B obj = new B();
        obj.confi();
    }
}