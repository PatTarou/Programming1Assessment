import java.io.FileNotFoundException;

public class AlbumDatabase {
    public static void main(String[] args) throws FileNotFoundException {
        Album.main();
        AlbumCollection mainProgram = new AlbumCollection(Album.albumArray);
    }
}
