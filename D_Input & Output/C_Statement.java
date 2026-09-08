import java.util.Scanner;
public class C_Statement{
    public static void main(String[]args){
      Scanner input=new Scanner(System.in);
      System.out.print("Please enter your age:");
      int Age=input.nextInt();
       if (Age>=18){
        System.out.println("He is allowed to vote!");
       }else{
        System.out.println("Arrest him or her!");
       }
       
    }
}