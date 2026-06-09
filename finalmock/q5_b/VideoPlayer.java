package finalmock.q5_b;

public class VideoPlayer implements Playable {
    @Override
    public void play() {
        MediaManager.incrementCount();
        System.out.println("Playing Video");
    }
}
