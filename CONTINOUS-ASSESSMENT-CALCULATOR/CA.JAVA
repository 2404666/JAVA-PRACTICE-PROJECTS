import java.util.Scanner;

public class ContinuousAssessment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int ca = 0;

        
        System.out.print("Enter score for Course 1: ");
        int score1 = input.nextInt();

        System.out.print("Enter score for Course 2: ");
        int score2 = input.nextInt();

        System.out.print("Enter score for Course 3: ");
        int score3 = input.nextInt();

        
        if (score1 > 20) {
            ca += score1;
        } else if (score1 < 10) {
            ca += score1 * 2;
        }

       
        if (score2 > 20) {
            ca += score2;
        } else if (score2 < 10) {
            ca += score2 * 2;
        }

       
        if (score3 > 20) {
            ca += score3;
        } else if (score3 < 10) {
            ca += score3 * 2;
        }

        System.out.println("\n==== FINAL CA SCORE ====");
        System.out.println("Final CA Score: " + ca);
        
    
    }
}