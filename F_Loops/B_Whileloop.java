// while loop repeats while a codition is true.
import java.util.Scanner;
public class B_Whileloop{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=input.nextInt();
        System.out.print("Enter your name:");
        String name=input.nextLine();
        int i=1;
        while (i<=num){
            System.out.println(i);
            i++;
    }
}
}