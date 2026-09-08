import java.util.Scanner;
public class D_2_Parameters_ReturnValues_Scanner{
  static String checkAge(int age){
        if (age >=18){
          return "Adult";}
        else
         { return "Minor"  ;}
      } 


  public static void main(String[]args){
    Scanner input=new Scanner(System.in);
    System.out.print("Enter your name:");
    String name =input.nextLine();
    System.out.print("Enter your age:");
    int age=input.nextInt();
    String result =checkAg e(age);
    System.out.print("He is a/an "+ result);
  }
}