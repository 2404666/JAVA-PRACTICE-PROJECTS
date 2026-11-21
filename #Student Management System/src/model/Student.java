package model;
public class Student{
    private  int studentId;
    private String name;
    private int age;
    private String gender;
    private String program;
    private int level;
    private String email;

 public Student(int studentId,String name,int age,String gender,String program,int level,String email){
    this.studentId=studentId;
    this.name=name;
    this.age=age;
    this.gender=gender;
    this.program=program;
    this.level=level;
    this.email=email;   
 }
    public int getStudentId(){
        return studentId;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getGender(){
        return gender;
    }
    public String getProgram(){
        return program;
    }
    public int getLevel(){
        return level;
    }
    public String getEmail(){
        return email;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setGender(String gender){
        this.gender=gender;
    }
    public void setProgram(String program){
        this.program=program;
    }
    public void setLevel(int level){
        this.level=level;
    }
    public void setEmail(String email){
        this.email=email;
    }
 }   
 