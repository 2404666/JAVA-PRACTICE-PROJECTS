import java.util.Scanner;
 public class Forloop{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=input.nextInt();
System.out.print("Enter your name:");
String name=input.nextLine();
        for (int i=1;i<=num;i++){
            System.out.println(i);
        }
        
    }
 }