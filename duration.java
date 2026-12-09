
import java.io.*;
import java.util.*;

public class duration implements Comparable<duration> {

    int hours;
    int minutes;
    int seconds;

    public duration(int hour, int minute, int second) {
        hours = hour;
        minutes = minute;
        seconds = second;
    }

    public int getHour() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    @Override
    public int compareTo(duration o) {
        return 1;
    }

    public static void main(String[] args) throws FileNotFoundException {
        File file;
        Scanner scan;

        file = new File(System.getProperty("user.dir") + "/albums.txt");
        //gets the file from the directory otherwise would have to copy from path.


        scan = new Scanner(file);

        do {
            String currentLine = scan.nextLine();
            if (currentLine.substring(0,1) != "0"){
                assert true;
                //pass
            } else {
                duration
            }
        } while (scan.hasNextLine());

    }
}
