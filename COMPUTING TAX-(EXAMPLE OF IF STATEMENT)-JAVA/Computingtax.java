import java.util.Scanner;

public class Computingtax {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input filing status
        System.out.println("0 - Single filer");
        System.out.println("1 - Married filing jointly");
        System.out.println("2 - Married filing separately");
        System.out.println("3 - Head of household");

        System.out.print("Enter filing status: ");
        int status = input.nextInt();

        // Input taxable income
        System.out.print("Enter taxable income: ");
        double income = input.nextDouble();

        double tax = 0;

        if (status == 0) { // Single filer
            if (income <= 8350)
                tax = income * 0.10;
            else if (income <= 33950)
                tax = 8350 * 0.10 +
                        (income - 8350) * 0.15;
            else if (income <= 82250)
                tax = 8350 * 0.10 +
                        (33950 - 8350) * 0.15 +
                        (income - 33950) * 0.25;
            else if (income <= 171550)
                tax = 8350 * 0.10 +
                        (33950 - 8350) * 0.15 +
                        (82250 - 33950) * 0.25 +
                        (income - 82250) * 0.28;
            else if (income <= 372950)
                tax = 8350 * 0.10 +
                        (33950 - 8350) * 0.15 +
                        (82250 - 33950) * 0.25 +
                        (171550 - 82250) * 0.28 +
                        (income - 171550) * 0.33;
            else
                tax = 8350 * 0.10 +
                        (33950 - 8350) * 0.15 +
                        (82250 - 33950) * 0.25 +
                        (171550 - 82250) * 0.28 +
                        (372950 - 171550) * 0.33 +
                        (income - 372950) * 0.35;
        }
        else {
            System.out.println("Only single filer implemented.");
            System.exit(0);
        }

        System.out.printf("Tax is $%.2f\n", tax);

        input.close();
    }
}