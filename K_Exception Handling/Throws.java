// Throws allow us to declare a method that it will throw an exception
 public class Throws{
     static void checkAge(int age) throws Exception{
    if (age < 18){
        throw new Exception("Age is too low.");
    }
    System.out.println("Access granted.");
 }
 public static void main(String[] args){
     try{
        checKAge(15);
     }catch(Exception e){
     System.out.println(e.getMessage());
     }
 }
}