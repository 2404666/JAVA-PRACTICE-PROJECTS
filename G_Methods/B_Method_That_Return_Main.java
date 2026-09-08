// A method can also return a value. The return type of the method must be specified in the method declaration.
// Java allows us to create multiple methods with the same name as long as their parameter lists are different.This method is called overloading

public class B_Method_That_Return_Main{
    public static  int add(int a,int b){
        return a + b;   
    }
      static double multiply(double a,double b){
        return a * b;
      }
    public static void main(String[] args){
        int result = add( 5,76);
        double result2 = multiply( 5.5,7.8);
        System.out.println("ANSWER: "+ result);
        System.out.println("ANSWER: "+ result2);
    }
}