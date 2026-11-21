import java.util.Scanner;
import model.Student;
import service.StudentService;
public class Main{
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        StudentService studentService =new StudentService();
        boolean running =true;
        while(running){
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Students");
            System.out.println("2. View Students");
            System.out.println("3. Search Students");
            System.out.println("4. Update Students");
            System.out.println("5. Delete Students");
            System.out.println("6. Exit Students");
            System.out.println("\nEnter your choice:");
            int choice = input.nextInt();
        }
    }
}