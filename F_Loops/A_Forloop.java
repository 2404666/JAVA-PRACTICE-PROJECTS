import java.util.Scanner;
 public class A_Forloop{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=input.nextInt();
System.out.print("Enter your name:");
String name=input.nextLine();
        for (int i=1;i<=num;i++ )// 1-- for decrementing the value of i we can use i-- instead of i++ and for (int i=num;i>=1;i--) for decrementing the value of i from num to 1
            {
                if(i==3){
                else if(i==5){
                    continue;// continue statement skips the current iteration of the loop and moves to the next iteration.
                }
                else if(i==7){
                    break;// break statement terminates the loop and exits the loop.
                }
                else
                
            System.out.println(i);}
        }
        
    }
 }