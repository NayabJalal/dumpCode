package javadev.inheritance;

public class Vehicle {
    public void accelerate(){
        System.out.println("Accelerating.....");
    }
    public void turnRight(){
        System.out.println("Turning Right.....");
    }
    public void turnLeft(){
        System.out.println("Turning left.....");
    }
    public void applyBrake(){
        System.out.println("ApplyingBrake.....");
    }

    public Vehicle(String type){
        System.out.println("Vehicle Constructor Called......"+type);
    }
}
