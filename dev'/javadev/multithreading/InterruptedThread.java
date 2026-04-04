package javadev.multithreading;

public class InterruptedThread extends Thread{
    public void run(){
        System.out.println("A : " + Thread.interrupted()); //true -> False
        //System.out.println(Thread.currentThread().isInterrupted()); //true -> true
        try {
            for (int i = 1; i <=5 ; i++) { //true
                Thread.sleep(1000); //otherwise normal behaviour
                System.out.println(i);
                System.out.println("B : " + Thread.interrupted());
            }
        }
        catch (Exception e){
            System.out.println(e); //Sleep Interrupted ---
        }
    }

    public static void main(String[] args) {
        InterruptedThread t = new InterruptedThread();
        t.start();
        t.interrupt();
    }
}
