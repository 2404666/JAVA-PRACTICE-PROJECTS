import java.util.Scanner;

public class A_Divisible {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Divisible by both 2 and 3
        System.out.println("Is " + number + " divisible by 2 and 3? "
                + (number % 2 == 0 && number % 3 == 0));

        // Divisible by either 2 or 3
        System.out.println("Is " + number + " divisible by 2 or 3? "
                + (number % 2 == 0 || number % 3 == 0));

        // Divisible by 2 or 3, but not both
        System.out.println("Is " + number + " divisible by 2 or 3, but not both? "
                + (number % 2 == 0 ^ number % 3 == 0));

        input.close();
    }
}