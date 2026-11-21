import java.io.FileReader;
import java.io.IOException;
public class File_Reader {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("example1.txt"); //This line creates a FileReader object named reader, which is used to read data from the file "example1.txt".
            int character;
            while ((character = reader.read()) != -1) { //This loop reads characters from the file one by one until the end of the file is reached (indicated by -1).
                System.out.print((char) character); //This line casts the integer value of the character to a char and prints it to the console.
            }
            reader.close(); //This line closes the FileReader, releasing any system resources associated with it.
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}