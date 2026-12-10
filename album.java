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
}
