package javadev.inheritance;

public class Car extends Vehicle{
    public Car(){
        super("XYZ"); //otherwise Compiler error!!!!
        System.out.println("Car Constructor Called.....");
        //super("xyz") //Error, Super at first line!!!
    }
}
