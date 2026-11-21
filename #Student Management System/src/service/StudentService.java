package service;
import model.Student;
import java.util.ArrayList;
public class StudentService{
       private ArrayList<Student> students =new ArrayList<>();
        public boolean addStudent(Student student){
          for (Student existingStudent :students){
            if (existingStudent.getStudentId() == student.getStudentId()){
                return false;
            }
          }
          students.add(student);
          return true; }
       public void viewStudent(){
        if (students.isEmpty()){
            System.out.println("No students found.");
            return;
        }
        for(Student student:students){
            System.out.println("ID: "+student.getStudentId());
            System.out.println("Name: "+student.getName());
            System.out.println("Age: "+student.getAge());
            System.out.println("Gender: "+student.getGender());
            System.out.println("Program: "+student.getProgram());
            System.out.println("Level: "+student.getLevel());
            System.out.println("E-mail: "+student.getEmail());
            System.out.println("-------------------------------------------");
        }
       }
      public Student searchStudent(int studentId){
        for(Student student:students){
            if(student.getStudentId() == studentId){
                return student;
            }
        }
        return null;
      }
      public boolean updateStudent(int studentId,String name,int age,String gender,String program,int level,String email){
        Student student =searchStudent(studentId);
        if(student == null){
            return false;
        }
        student.setName(name);
        student.setAge(age);
        student.setGender(gender);
        student.setProgram(program);
        student.setLevel(level);
        student.setEmail(email);
        return true;
      }
      public boolean deleteStudent(int studentId){
        Student student=searchStudent(studentId);
        if(student ==null){
            return false;
        }
        students.remove(student);
        return true;
      }
   }
