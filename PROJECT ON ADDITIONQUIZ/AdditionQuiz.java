import java.util.Scanner;

public class AdditionQuiz {
    public static void main(String[] args) {

        // Generate two random single-digit integers (0–9)
        int number1 = (int)(Math.random() * 10);
        int number2 = (int)(Math.random() * 10);

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Prompt the user
        System.out.print("What is " + number1 + " + " + number2 + "? ");

        // Read the answer
        int answer = input.nextInt();

        // Check whether the answer is correct
        System.out.println(
            number1 + " + " + number2 + " = " + answer + " is " +
            (number1 + number2 == answer)
        );

          int result = number1 + number2;
          if (answer == result) {
              System.out.println("Correct!");
          } else {
              System.out.println("Wrong. The correct answer is " + result);
          }
    }
}