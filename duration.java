
import java.io.*;
import java.util.*;

public class Duration implements Comparable<Duration> {

    int hours;
    int minutes;
    int seconds;

    public Duration(int hour, int minute, int second) {
        this.hours = hour;
        this.minutes = minute;
        this.seconds = second;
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
    public int compareTo(Duration b) {
        //if (this.hours < b.hours) 
        return 0;
    }

        
    public String toString(){
        return "hi";
    }

    public static ArrayList<Duration> durationArray;
    //make accessible in different classes

    public static void main() throws FileNotFoundException {
        File file;
        Scanner scan;
        durationArray = new ArrayList<Duration>();

        file = new File(System.getProperty("user.dir") + "/albums.txt");
        //gets the file from the directory otherwise would have to copy from path.

        scan = new Scanner(file);

        do {
            String currentLine = scan.nextLine();
            if (!(currentLine.substring(0, 1).equals("0"))) {
                assert true;
                //pass
            } else {
                int hour = Integer.parseInt(currentLine.substring(0, 1));
                int minute = Integer.parseInt(currentLine.substring(2, 4));
                int second = Integer.parseInt(currentLine.substring(5, 7));

                //read and casts substrings from the textfile into integers
                durationArray.add(new Duration(hour, minute, second));
            }
        } while (scan.hasNextLine());
        scan.close();
    }
}