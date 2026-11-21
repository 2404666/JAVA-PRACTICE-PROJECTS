// Filewriter alllows us to write data ti files in java.
import java.io.FileWriter;
import java.io.IOException;
public class File_Writer {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("example1.txt", true); //This line creates a FileWriter object named writer, which is used to write data to the file "example1.txt". The second argument 'true' indicates that data will be appended to the file if it already exists.
            writer.write("Hello, this is a sample text written to the file.\n"); //This line writes the specified string to the file. The '\n' adds a new line after the text.
            writer.close(); //This line closes the FileWriter, ensuring that all data is flushed and resources are released.
            System.out.println("Data written to the file successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}                     