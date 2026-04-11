package javadev.Association.aggregation;

public class MusicPlayer {
    private String name;
    public MusicPlayer(String name){
        this.name = name;
    }
    public void start(){
        System.out.println("Music Player started.....");
    }
    public void stop(){
        System.out.println("Music Player stopped.....");
    }

}
