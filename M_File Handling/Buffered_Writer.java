import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException
public class Buffered_Writer{
    public static void main(String[] args){
        try{
           BufferedWriter writer=new BufferedWriter(new FileWriter("example1.txt",true));
           writer.write("Hello, this is a sample text written to the file using BufferedWriter.\n");
           writer.close();
           System.out.println("Data written to the file successfully");
        }catch(IOException e){
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}