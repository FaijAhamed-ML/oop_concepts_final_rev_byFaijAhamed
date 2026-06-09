package finalmock.q5_b;

import java.util.ArrayList;

public class MediaManager {
    private static int counter=0;
    public static  void incrementCount(){
        counter++;
    }
    public static void main(String[] args) {

        ArrayList<Playable> playables = new ArrayList<>();

        playables.add(new VideoPlayer());
        playables.add(new AudioPlayer());

        for (Playable item: playables){
            item.play();
        }

        System.out.println("Total Number of Playables: "+counter);


    }
}
