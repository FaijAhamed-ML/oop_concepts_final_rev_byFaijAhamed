package finalmock.q5_b;

public class AudioPlayer implements Playable {
    @Override
    public void play() {
        MediaManager.incrementCount();
        System.out.println("Playing Audio");
    }
}
