// A constructor allows us to initialize the object when we create it.
class Student{
    String name;
    int age;
    double gpa;
    Student(String name,int age,double gpa){
        this.name=name; // This.name refer to the object's attribute and the name on the right is the parameter
        this.age=age;
        this.gpa=gpa;
    }

    void introduce(){
       System.out.println("Name: " + name);
       System.out.println("Age: " + age );
       System.out.println("GPA: " + gpa);
    }
}
public class B_Constructors{
    public static void main(String[]args){
        Student student1=new Student("Kofi",20,3.54);
        Student student2=new Student("VINCENT",32,4.0);

        student1.introduce();
        student2.introduce();
    }
}