package java_concepts.interfaces;

public class Car implements Engine , MediaPlayer{


    @Override
    public void start() {
        System.out.println("Car is starting..");
    }

    @Override
    public void stop() {
        System.out.println("car is Stoping");
    }

    @Override
    public void play() {
        System.out.println("song is playing");
    }

    @Override
    public void pause() {
        System.out.println("song is paused");
    }
}
