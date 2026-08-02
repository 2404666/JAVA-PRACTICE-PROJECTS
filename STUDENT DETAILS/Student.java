import java.util.Scanner;
 public class Student{
    public static void main(String[]args){
       
        Scanner Input=new Scanner(System.in);
        System.out.print("Enter your name:");
        String name=Input.nextLine();
        System.out.print("Enter your age:");
        int Age=Input.nextInt();
        System.out.print("Enter your height:");
       double Height=Input.nextDouble();
       Input.nextLine();// clear buffer
        System.out.print("Enter your department:");
        String Department=Input.nextLine();
        
        System.out.print("Enter your e-mail account:");
        String Emailaccount=Input.nextLine();
        System.out.print("Enter your phone number:");
        int phoneNumber=Input.nextInt();
        Input.nextLine();// clear buffer
        System.out.print("Enter your area of residence:");
        String areaOfresidence=Input.nextLine();
    
        System.out.print("Enter your level:");
        String Level=Input.nextLine();
        
        System.out.println("\n---STUDENT DETAILS---");
        System.out.println("Name: "+name);
        System.out.println("Age: "+Age);
        System.out.println("Height: "+Height);
        System.out.println("Department: "+Department);
        System.out.println("E-mail Account: "+Emailaccount);
        System.out.println("Phone Number: "+phoneNumber);
        System.out.println("Area of Residence:"+areaOfresidence);
        System.out.println("Level:"+Level);
    }
 }