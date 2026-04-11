package javadev.multithreading;

class Hey extends Thread{
    public void run(){
        for (int i = 1; i <=100 ; i++) {
            System.out.println("hi");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class Byee extends Thread{
    public void run(){
        for (int i = 1; i <=100 ; i++) {
            System.out.println("hello");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class Threadss {
    public static void main(String[] args) {
        Hey obj1 = new Hey();
        Byee obj2= new Byee();
        obj1.start();
        //System.out.println("-----------------------------------------");
//        System.out.println(obj1.getPriority());
        // to check current priority of a thread
        //range - 1<10(max priority)
        // 5 normal priority
        //obj2.setPriority(Thread.MAX_PRIORITY);
        // to give priority to scheduler
        obj2.start();
        // if u want to use both execute together, we use thread or multi-threads;
        // and it can be  done by when u add class name with - (extend Thread) keyword
        // not work cuz just by mentioning thread it will not create new thread for u
        // you have to write obj1.start / obj2.start
        // and show should be written as run();
        // done by scheduler in os and use time-sharing



//        try {
//            Thread.sleep(10);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        it is used so that the execution will go to the waiting stage or block stage

    }
}
