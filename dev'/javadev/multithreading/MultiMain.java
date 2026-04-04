package javadev.multithreading;

public class MultiMain { ////Performing Multi task from Multi Thread!!
    public static void main(String[] args) {
        MultiThread1 t1 = new MultiThread1();
        t1.start();
        MultiThread2 t2 = new MultiThread2();
        t2.start();
    }
}
