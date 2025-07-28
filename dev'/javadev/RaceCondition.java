//package javadev;
//
//class Counter{
//    int count=0;
//    public void increment(){
//        count++;
//    }
//}
//
//public class RaceCondition {
//    public static void main(String[] args) {
//        Counter c = new Counter();
//        Runnable obj1 = () -> {
//            for (int i = 1; i <=1000 ; i++) {
//                c.increment();
//            }
//        };
//        Runnable obj2 = () -> {
//            for (int i = 1; i <=1000 ; i++) {
//                c.increment();
//            }
//        };
//        Thread t1 = new Thread(obj1);
//        Thread t2 = new Thread(obj2);
////        public Thread(Runnable task) { task is the object
////            this(null, null, 0, task, 0, null);
////        }
//        t1.start();
//        t2.start();
//        System.out.println(c.count);
//    }
//}
//
package javadev;

import java.io.IOException;

class Counter {
    int count;

    public synchronized void increment() {
        count++;
    }
}

public class RaceCondition {
    public static void main(String[] args) throws InterruptedException{
        Counter c = new Counter();

        Runnable obj1 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };
        Runnable obj2 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        try {
            t1.join(); // Wait for t1 to complete
            t2.join(); // Wait for t2 to complete
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Count: " + c.count); // Expect different random values!
    }
}

