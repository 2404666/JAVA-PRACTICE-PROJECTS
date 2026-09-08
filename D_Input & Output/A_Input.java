// java uses scanner class to take input from user
import java.util.Scanner;
public class A_Input{
    public static void main(String[]args){
        System.out.println("----STUDENT DETAILS--"); // Output with println() method:it will print the output in new line
        Scanner input=new Scanner(System.in); // This line create a Scanner object called input that can be used to read input from the user.
        System.out.print("Enter your name:"); // Output with print() method: it will print the output in same line
    
        // READING STRING INPUT
        String name=input.nextLine();
        int age=input.nextInt(); // READING INTEGER INPUT
        System.out.println("Your age is:"+age);
        double marks=input.nextDouble(); // READING DOUBLE INPUT
        System.out.println("Your marks are:"+marks);
        // READING BOOLEAN INPUT
        System.out.print("Are you a student? (true/false):");
        boolean isStudent=input.nextBoolean();
        System.out.println("Are you a student? " + isStudent);
        // READING FLOAT INPUT
        System.out.print("Enter your height (in meters):");
        float height=input.nextFloat();
        System.out.println("Your height is: " + height + " meters");
    
        System.out.print("Enter your gender (M/F):");
        char gender=input.next().charAt(0); // READING CHARACTER INPUT
       
    }
}