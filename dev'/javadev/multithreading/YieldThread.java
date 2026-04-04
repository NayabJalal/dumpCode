package javadev.multithreading;

public class YieldThread extends Thread{
    public void run(){
        for (int i = 1; i <= 5 ; i++) {
            System.out.println(Thread.currentThread().getName() + " : " +i);
        }
    }

    public static void main(String[] args) {
        YieldThread t = new YieldThread();
        t.start();
        Thread.yield();
        for (int i = 1; i <= 5 ; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);
        }
    }
}
