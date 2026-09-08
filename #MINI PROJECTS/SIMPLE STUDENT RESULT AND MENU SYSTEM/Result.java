import java.util.Scanner;
public class Result{
    public static void main(String[]args){
        Scanner input =new Scanner(System.in);
        System.out.print("Enter your name:");
        String name =input.nextLine();
        System.out.print("Enter your age:");
        int age =input.nextInt();
        System.out.print("Enter your score:");
        double score =input.nextDouble();
        // IF Statement
        if (age>=18){
            System.out.print("You are eligible to write the exams!")
        }

        // IF ELSE Statement
        if (score>=50){
            System.out.println("Congratulations! You have passed the exams.");
        }else{
            System.out.println("Sorry! You have failed the exams.");
        }

        // ELSE IF Statement
         if (score >=50){
            System.out.println("Grade:A");
         }else if (score>=70){
           System.out.println("Grade:B");
         }else if (score>=60){
            System.out.println("Grade:C");
         }else if (score>=50){
            System.out.println("Grade:D");
         }else{
            System.out.println("Grade:F");
         } 
         
         // NESTED IF
         if (score>=50){
            if(age >=18){
                System.out.println("You are an adult student who passed.");
            }
         }

         // LOGICAL OPERATORS
         if (age >=18 && score>=50){
            System.out.println("You are eligible for the program");
         }

         // SWITCH
         

    }
}