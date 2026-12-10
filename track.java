import java.io.*;
import java.util.*;

public class Track {
    String name;
    String artist;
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



    public static void main(String[] args) throws FileNotFoundException {
        File file;
        Scanner scan;

        file = new File(System.getProperty("user.dir") + "/albums.txt");
        //gets the file from the directory otherwise would have to copy from path.


        scan = new Scanner(file);

        do{
            
        } while (scan.hasNextLine());
    }
}
