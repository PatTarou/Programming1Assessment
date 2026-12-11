import java.io.*;
import java.util.*;

public class Track {
    String name;
    Duration duration;

    public Track(String trackName, Duration trackLength){
        this.name = trackName;
        this.duration = trackLength;

    }

    public String getName(){
        return name;
    }

    public Duration getDuration(){
        return duration;
    }

    
    public String toString(){
        return "hi";
    }

    public static ArrayList<Track> trackArray;

    public static void main() throws FileNotFoundException {
        File file;
        Scanner scan;
        trackArray = new ArrayList<Track>();

        Duration.main();
        //initialise the main method from duration to be able to get contents of the durationArray

        file = new File(System.getProperty("user.dir") + "/albums.txt");
        //gets the file from the directory otherwise would have to copy from path.

        scan = new Scanner(file);

        int counter = 0;

        do{
            String currentLine = scan.nextLine();
            if (!(currentLine.substring(0,1).equals("0"))){
                assert true;
                //pass
            } else {
                String trackName = currentLine.substring(10);
                //read name of the track
                Duration trackDuration = Duration.durationArray.get(counter);
                //get the duration of the track from the durationArray created in duration class.

                trackArray.add(new Track(trackName, trackDuration));
                counter++;
            }
        } while (scan.hasNextLine());
        scan.close();
    }
}
