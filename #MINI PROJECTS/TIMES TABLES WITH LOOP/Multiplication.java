import java.util.Scanner;
 public class Multiplication{
    public static void main(String[]args){
        Scanner input =new Scanner(System.in);
         System.out.print("Enter your number:");
         int Num=input.nextInt();

         for(int i=1;i<=12;i++){
            System.out.println(Num + "X" + i+ "="+(Num * i));
         }
    }
 }