package javadev.multithreading;

public class JoinThread extends Thread{
    static Thread main;
    public void run(){

        for (int i = 1; i <=5 ; i++) {
            try {
                main.join();
                Thread.sleep(1000); //-1 - IllegalArgumentException
            }
            catch (Exception e){
                System.out.println(e);
            }

            System.out.println(i + " : " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        main = Thread.currentThread();
        JoinThread t = new JoinThread();
        t.start();
        //t.join();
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
}
