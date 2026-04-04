package javadev.multithreading;

public class DaemonThread extends Thread{
    public void run(){
        System.out.println("Child Thread"); //Thread -0 (Daemon Thread)
    }

    public static void main(String[] args) { //Main Thread
        //We cannot create main thread as daemon thread
        //Thread.currentThread().setDaemon(true); //Exception - IllegalThreadState...
        System.out.println("Main Thread"); //This line is must be written otherwise the o/p will be nothing
        //Daemon Thread provides Service to the Thread
        DaemonThread t = new DaemonThread();
        t.setDaemon(true);
        t.start();
        //t.setDaemon(true); //Exception - IllegalThreadState...
    }
}
