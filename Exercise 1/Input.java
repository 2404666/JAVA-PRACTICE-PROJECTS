import java.util.Scanner;
public class Input{
    public static void main(String[]args){
        System.out.println("----STUDENT DETAILS--");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your name:");
        String name=input.nextLine();
        System.out.println("Hello "+name);
    }
}