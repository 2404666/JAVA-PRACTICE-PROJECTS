import java.util.Scanner;
public class B_Interaction{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.print("ENTER THE FIRST NUMBER:");
        int number1=input.nextInt();
        System.out.print("ENTER THE SECOND NUMBER:");
        int number2=input.nextInt();

    System.out.println("SUM:" +(number1+number2));
    System.out.println("DIFFERENCE:" +(number1-number2));
    System.out.println("PRODUCT:" +(number1*number2));
    System.out.println("QUOTIENT:" +(number1/number2));
    System.out.println("REMAINDER:"+(number1%number2));


    }
}