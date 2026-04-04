package javadev.multithreading;

public class ThreadTest extends Thread{
    public void run(){
        System.out.println("ThreadTask");
        System.out.println(Thread.currentThread().getName()); //Thread -0
    }
    public static void main(String[] args) {
        System.out.println("Hello");
        System.out.println(Thread.currentThread().getName()); //main
        //Thread.currentThread().setName("NayabJalal");
        //System.out.println(Thread.currentThread().getName());  //NayabJalal
       // System.out.println(10/0); //Exception in Thread "NayabJalal"
        ThreadTest t1 = new ThreadTest();
        t1.start();
        System.out.println(Thread.currentThread().getName()); //main
    }
}
