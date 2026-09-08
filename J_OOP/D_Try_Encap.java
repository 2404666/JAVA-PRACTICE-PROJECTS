class Student{
    private String name;
    private int age;
    private double gpa;
     public void setName(String name){
          this.name=name;
     }
     public String getname(){
        return name;
     }
     public void setAge(int age){
       if(age >=0){
        this.age=age;
       } else{
        System.out.println("Age cannot be negative");
       } 
     }
     public  int getAge(){
        return age;
     }
    public void setGpa(double gpa){
       if(gpa>=0 && gpa <=4.0){
        this.gpa=gpa;
       } else{
        System.out.println("Invalid GPA");
       }
    }
    public double getGpa(){
        return gpa;
    }
}
public class D_Try_Encap{
    public static void main(String[] args){
        Student student =new Student();
        student.setName("Kofi");
        student.setAge(30);
        student.setGpa(5.89);

        System.out.println("Name: "+student.getName());
         System.out.println("Age: "+student.getAge());
          System.out.println("GPA: "+student.getGpa());
    }
}