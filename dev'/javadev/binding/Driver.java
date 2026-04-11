package javadev.binding;

public class Driver {
    public static void main(String[] args) {
        Parent p = new Parent();
        p.show();
        p.display();


        p = new Child();
        p.show();
        p.display();
    }
}
