package javadev.multithreading;

public class SingleThread extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }

    public static void main(String[] args) { //Thread 1 - By JVM
        SingleThread t = new SingleThread();
        t.start(); //Performing Single task from Single Thread!! //Thread-0
        SingleThread t2 = new SingleThread();
        t2.start();//Performing Single task from Multiple Thread!!  //Thread-1
    }
}
