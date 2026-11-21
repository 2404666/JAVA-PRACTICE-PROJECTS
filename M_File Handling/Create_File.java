// File handling is a crucial aspect of programming that allows developers to create, read, write, and manipulate files within their applications. In Java, the `java.io` package provides classes and methods to handle file operations effectively.
import java.io.File;
import java.io.IOException;
public class Create_File {
    public static void main(String[] args) {
        File file1 = new File("example1.txt"); //This line creates a new File object named file1, representing a file named "example1.txt". The file is not created on the disk yet; it only exists as an object in memory. 
        if (file1.exists()) {
            System.out.println("File already exists: " + file1.getName());
        } else {
            try {
                // Using the createNewFile() can cause an IOException so exception handling is been introduced by the use of try and catch block.
                if (file1.createNewFile()) {
                    System.out.println("File created: " + file1.getName());
                } else {
                    System.out.println("Failed to create the file.");
                }
                 System.out.println("Name: " + file1.getName()); //This line prints the name of the file represented by the file1 object.
            System.out.println("Path: " + file1.getAbsolutePath());// This gives the exact location of the file.
            System.out.println("Is file: " + file1.isFile());// This checks if the file1 object it's a file
            System.out.println("Is Directory: " + file1.isDirectory());// This checks if the file1 object it's a folder.
            } catch (IOException e) {
                System.out.println("An error occurred while creating the file.");
                e.printStackTrace();
            }
        }
    }
}