import java.io.*;
import java.util.*;

public class Album {
    String artist;
    String albumTitle;
    int releaseYear;
    ArrayList<Track> trackList;

    public Album(String artistName, String title, int year, ArrayList<Track> tracks){
        this.artist = artistName;
        this.albumTitle = title;
        this.releaseYear = year;
        this.trackList = tracks;
    }
    
    public String getArtist(){
        return artist;
    }

    public String getTitle(){
        return albumTitle;
    }

    public int getYear(){
        return releaseYear;
    }
    
    public ArrayList<Track> getTracks(){
        return trackList;
    }

        
    public String toString(){
        return "hi";
    }

    public static ArrayList<Album> albumArray;

    public static void main() throws FileNotFoundException{
        File file;
        Scanner scan;
        albumArray = new ArrayList<Album>();

        file = new File(System.getProperty("user.dir") + "/albums.txt");
        //gets the file from the directory otherwise would have to copy from path.

        scan = new Scanner(file);

        int albumCounter = 0;
        int trackArrayCounter = 0;

        Track.main();

        do{
            String currentLine = scan.nextLine();
            if (!currentLine.substring(0,1).equals("0")){
                String artist = currentLine.substring(0, currentLine.indexOf(':'));
                String title = currentLine.substring(currentLine.indexOf(':')+2,currentLine.indexOf('(')-1);
                int yearRelease = Integer.parseInt(currentLine.substring(currentLine.indexOf('(')+1,currentLine.indexOf(')')));
                ArrayList<Track> trackList = new ArrayList<Track>();

                albumArray.add(new Album(artist, title, yearRelease, trackList));
                albumCounter++;
            } else {
                albumArray.get(albumCounter-1).trackList.add(Track.trackArray.get(trackArrayCounter));
                trackArrayCounter++;
            }

        }while (scan.hasNextLine());
        scan.close();
    }
}
