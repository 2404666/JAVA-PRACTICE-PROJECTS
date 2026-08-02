import java.util.Scanner;
public class Technician{
    public static void main(String[]args){
        Scanner Its=new Scanner(System.in);
        System.out.print("ENTER YOUR NAME:");
        String Name=Its.nextLine();
        
        System.out.print("ENTER YOUR AGE:");
        int Age=Its.nextInt();
        Its.nextLine();
        System.out.print("ENTER YOUR INDEX NUMBER:");
        String indexNumber=Its.nextLine();

System.out.println("\n--STUDENT DETAILS---");
System.out.println("Name:"+Name);
System.out.println("Age:"+Age);
System.out.println("Index Number:"+indexNumber);

    }
}