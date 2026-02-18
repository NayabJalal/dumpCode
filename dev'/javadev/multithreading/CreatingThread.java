package javadev.multithreading;

//1st - Extending Thread Class
// class CreatingThread extends Thread{
//    @Override
//    public void run() {
//        System.out.println("Thread is running");
//    }
//}
//public class Test{
//    public static void main(String[] args) {
//        CreatingThread t = new CreatingThread();
//        t.start();
//    }
//}

import java.util.concurrent.*;

//2. using runnable
public class CreatingThread implements Runnable{
    @Override
    public void run() {

    }

    public static void main(String[] args) throws Exception{
        CreatingThread t = new CreatingThread();
        Thread t1 = new Thread(t);
        t1.start();


        //3. Using Lambda Exp -

//        Thread thread = new Thread(() -> {
//            System.out.println("Thread is running using Lambda");
//        });
//        thread.start();



        //4. Using Callable -
//        Callable<Integer> task  = () -> 10+20;
//        ExecutorService executorService = Executors.newSingleThreadExecutor();
//        Future<Integer> result = executorService.submit(task);
//
//        System.out.println(result.get()); // throws Exception
//
//        executorService.shutdown();
    }
}
