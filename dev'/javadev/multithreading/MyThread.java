package javadev.multithreading;

public class MyThread extends Thread{
    public MyThread(String name){
        super(name);
    }

    public void run(){
        for (int i = 0; i < 5; i++) {
            String a = " ";
            for (int j = 0; j < 10000; j++) {
                a+= "a";
            }
            System.out.println(Thread.currentThread().getName() + " - Priority : " + Thread.currentThread().getPriority() + " - count : "+ i);
            try {
                Thread.sleep(10);
            }
            catch (Exception e ){

            }
        }
    }

    public static void main(String[] args) throws InterruptedException{
        MyThread l = new MyThread("Low Priority Thread");
        MyThread m = new MyThread("Medium Priority Thread");
        MyThread h = new MyThread("High Priority Thread");
        l.setPriority(MIN_PRIORITY);
        m.setPriority(NORM_PRIORITY);
        h.setPriority(MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
    }
}
