import java.util.Scanner;
public class G_Switch{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.print("Please enter your age:");
        int Age=input.nextInt();
        switch(Age>=18?18:Age)// This line uses a ternary operator to check if the age is greater than or equal to 18. If it is, it assigns the value 18 to the switch statement; otherwise, it assigns the actual age entered by the user.
        {
            case 18:
                System.out.println("He is allowed to vote!");
                break;
            case 17:
                System.out.println("He is not allowed to vote!");
                break;
            default:
                System.out.println("Invalid age!");
        }
    }
}