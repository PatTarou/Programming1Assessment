import java.io.FileNotFoundException;
import java.util.*;

public class AlbumCollection implements Comparator<Album> {
    ArrayList<Album> Albums;
    
    public AlbumCollection(ArrayList<Album> albumCollection){
        this.Albums = albumCollection;
    }

    @Override
    public int compare(Album a, Album b){
        if (a.releaseYear < b.releaseYear) {
            return -1;
        } else if (a.releaseYear > b.releaseYear) {
            return 1;
        } else {
            return 0;
        }
    }

    public void getAlphabeticalOrder(){
        //for (int i = 0 ; i < this.Albums.size() ; i++){
            //this.Albums.sort(compare(this.Albums.get(i), this.Albums.get(i+1)));
        //}
    }

    public void getArtist(String artist){

    }

    public void getTitleLength(){

    }

    public void getLongestTrack(){

    }
    
    public void getLargestAlbum(){

    }
   
    public String toString(){
        return "hi";
    }

    public static void main(String[] args) throws FileNotFoundException{

    }
}
