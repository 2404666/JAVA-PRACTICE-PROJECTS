// Exception handling allows us to handle errors instead of letting the program crash unexpectedly
// And also exception is an event that occur during program execution that disrupts the normal flow of the program
import java.util.Scanner;
public class Try_catch_finally{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        try{
            System.out.println("Enter first number: ");
            int FN =input.nextInt();
                System.out.println("Enter second number: ");
            int SN =input.nextInt(); 
            int result=FN/SN;
            System.out.println("Result: " +result );
        }catch(ArithmeticException e){
            System.out.println("You cannot divide by zero");
        }catch(Exception e){
            System.out.println("Invalid input");
        }finally{
            System.out.println("Thank you for using the program");
        }
    }
}