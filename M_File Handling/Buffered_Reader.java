// Buffered Reader lets us read text line by line from a file in Java.
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Buffered_Reader{
    public static void main(String[] args){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("example1.txt")); //This line creates a BufferedReader object named reader, which is used to read text from the file "example1.txt" efficiently.
            String line;
            while((line = reader.readLine()) != null){ //This loop reads lines from the file one by one until the end of the file is reached (indicated by null).
                System.out.println(line); //This line prints the read line to the console.
            }
            reader.close(); //This line closes the BufferedReader, releasing any system resources associated with it.
        } catch(IOException e){
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}