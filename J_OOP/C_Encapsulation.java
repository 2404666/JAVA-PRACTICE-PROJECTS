// Encapsulation means protecting the data inside a class
//  and controlling how other parts of the program can access or change it.
//NOTE:In encapsulation we use the getters and setters to access and change values but the values are being protected

class Student{
    private String name;
    private int age;
    // Setter 
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
         return age;
    }
}
  public class C_Encapsulation{
    public static void main(String[]args){
        Student student =new Student();
        student.setName("Kofi");
        student.setAge(20);
        System.out.println(student.setName());
        System.out.println(student.setAge());
    }
  }