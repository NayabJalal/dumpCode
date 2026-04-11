package javadev.Association;

public class Car {
    Engine engine = new Engine();
    MusicPlayer musicPlayer = new MusicPlayer();

    public void startEngine(){
        engine.start();
    }
    public void startMusicPlayer(){
        musicPlayer.start();
    }
}
