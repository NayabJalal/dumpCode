package javadev.multithreading.syncro;

public class MovieBookApp extends Thread{
    static BookTheaterSeat b;
    int seat;
    public void run(){
        b.bookSeat(seat);
    }

    public static void main(String[] args) {
        b = new BookTheaterSeat();
        MovieBookApp x = new MovieBookApp();
        x.seat = 7;
        x.start();

        MovieBookApp y = new MovieBookApp();
        y.seat = 6;
        y.start();
        //Different o/p every time, So synchronization come into picture
        //it means that it can control accessibility of the resource for multiple Thread
    }
}
