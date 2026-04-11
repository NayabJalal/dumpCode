package javadev.Association.aggregation;

public class Main {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer("Sony");
        Car car = new Car("Brezza" , player);
        System.out.println("Car is : " +car.getName());
        car.startPlayer();
        car.stopPlayer();
    }
}
