package javadev.multithreading;

public class Priority extends Thread{
    public void run(){
        System.out.println("Child Thread " + Thread.currentThread().getPriority()); //Inherit from Parent
    }

    //Range - 0 to 10(OtherWise Exception)...........0 MIN_PRIORITY 5-NORM_PRIORITY and 10-MAX_PRIORITY
    //getPriority() and setPriority()
    public static void main(String[] args) {
        //main - 5 priority by default
        System.out.println(Thread.currentThread().getPriority());
        Priority t = new Priority();
        t.start();
    }
}
