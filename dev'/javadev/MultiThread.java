package javadev;

import java.lang.Override;
//class A implements Runnable{
//    public void run(){
//        for (int i = 1; i <=5 ; i++) {
//            System.out.println("hi");
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//    }
//}
//class Bbb implements Runnable {
//    public void run(){
//        for (int i = 0; i < 5; i++) {
//            System.out.println("Hello");
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//
//    }
//}
public class MultiThread {
    public static void main(String[] args) {
            Runnable obj1 = () -> {
            for (int i = 1; i <=5 ; i++) {
                System.out.println("hi");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
            Runnable obj2 = () -> {
                for (int i = 1; i <=5 ; i++) {
                    System.out.println("hello");
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            Thread t1 = new Thread(obj1);
            Thread t2 = new Thread(obj2);
    //        public Thread(Runnable task) { task is the object
    //            this(null, null, 0, task, 0, null);
    //        }
            t1.start();
            t2.start();
    }
}