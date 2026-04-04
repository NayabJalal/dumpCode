package javadev.multithreading;

public class SleepDemo extends Thread{
    public void run(){ //cannot write throws here! SO- tryCatch
        for (int i = 1; i <=5 ; i++) {
            try {
                Thread.sleep(1000); //-1 - IllegalArgumentException
            }
            catch (Exception e){
                System.out.println(e);
            }

            System.out.println(i + " : " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws Exception {
//        for (int i = 1; i <= 5; i++) {
//            Thread.sleep(1000);
//            System.out.println(i);
//        }
        SleepDemo t = new SleepDemo();
        t.start(); //Thread
        //t.run(); //Method

        SleepDemo t2 = new SleepDemo();
        t2.start();
        //t2.run();//Method
    }
}
