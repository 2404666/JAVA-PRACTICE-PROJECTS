import java.util.Scanner;
public class Gradingsystem{
    public static void main(String[]args ){
        Scanner input = new Scanner(System.in);
        System.out.print("ENTER STUDENT NAME:");
        String name =input.nextLine();
        System.out.print("ENTER THE ASSIGNMENT SCORE:");
        double assignmentScore=input.nextDouble();

        System.out.print("ENTER THE MIDSEMESTER SCORE:");
        double midsem = input.nextDouble();

        System.out.print("ENTER THE EXAM SCORE:");
        double exam =input.nextDouble();

        double totalscore =assignmentScore + midsem +exam ;
        double average = totalscore/3 ;
        char grade =0;
        if ( totalscore >=80){
            grade='A';
        }
         else if ( totalscore >=70){
            grade='B';
         }
         else if (totalscore >=60){
             grade ='C';
         }
         else if (totalscore >=50){
            grade ='D';
         }
         else if (totalscore >=40){
            grade ='E';
         } 
         else if (totalscore >=35){
            grade ='F';
         }
         
         System.out.println("\n==================================================");
         System.out.println("=== STUDENT PORTAL ====");
         System.out.println("ASSIGNMENT SCORE:" +assignmentScore );
         System.out.println("MIDSEMESTER:" + midsem );
         System.out.println("EXAM SCORE:" + exam);
         System.out.println("TOTAL SCORE:" + totalscore);
         System.out.println("AVERAGE SCORE:" + average);
        System.out.println("GRADE:" + grade);
    }
}