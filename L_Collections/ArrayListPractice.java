// ArrayList allows us grow and shrink data
import java.util.ArrayList;
public class ArrayListPractice{
    public static void main(String[] args){
        ArrayList<String> students =new ArrayList<>();
        students.add("Kofi");
        students.add("Ama");
        students.add("Yaw");
        System.out.println("Student:");
       System.out.println(students.get(1));     
     for (String student:students){
        System.out.println(students);
     }
     students.set(1,"Akosua");
     students.remove(2);
     System.out.println("Updated list:");
     System.out.println(students);
     System.out.println(students.size());
    }
}
