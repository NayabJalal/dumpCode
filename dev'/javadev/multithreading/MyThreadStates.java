package javadev.multithreading;

public class MyThreadStates extends Thread{
    @Override
    public void run() {
        System.out.println("RUNNING");
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e){
            System.out.println("Thread Interrupted" +e);
        }
    }

    public static void main(String[] args) throws InterruptedException{
        MyThreadStates t1 = new MyThreadStates(); //new
        System.out.println(t1.getState());
        t1.start();                           //runnable
        System.out.println(t1.getState());
        Thread.sleep(100);
        System.out.println(t1.getState());   //TIMED_WAITING
        t1.join();
        System.out.println(t1.getState());  //Terminated
    }
}
