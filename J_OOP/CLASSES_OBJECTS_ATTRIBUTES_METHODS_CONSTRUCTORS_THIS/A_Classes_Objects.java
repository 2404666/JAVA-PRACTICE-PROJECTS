// A class is a blueprint/template for creating objects
//for example
class Student {
     String name;
     int age;
     double gpa;
  // Methods inside classes
     void introduce(){
          System.out.println("My name is "+name);
          System.out.println("I am"+age +"years old");
          System.out.println("My GPA is "+ gpa);
     }
}
 
public class A_Classes_Objects{
     public static void main(String[]args){
// This class describe what a student should have

/*----------------OBJECTS----------
An object is an actual instance created from a class
FOR EXAMPLE */
Student student1=new Student();// now the student1 is the an object of the Student class

/*----------------ATTRIBUTES------------
Attributes are the data/properties belonging to an object
example */
student1.name ="kofi";
student1.age=20;
student1.gpa=3.56;
student1.introduce();
     }
}

