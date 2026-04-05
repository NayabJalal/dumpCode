package javadev.multithreading.syncro;

public class BookTheaterSeat {
    int total_seat = 10;
    //synchronized -> method, it can synchronize every thing present in the method,
    // which is  not needed so instead of method we can use Synchro Block.
    //static synchronized
    void bookSeat(int seat){
        synchronized (this) {
            if (total_seat >= seat) {
                System.out.println(seat + " Seat Booked Successfully");
                total_seat = total_seat - seat;
                System.out.println("Seats Left " + total_seat);
            } else {
                System.out.println("Seat cannot be booked :)");
                System.out.println("Seat Left " + total_seat);
            }
        }
    }
}
