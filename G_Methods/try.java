import java.util.Scanner;
public class try{
     static int add(int num1,int num2){
        return num1+num2;
              }
     static int subtract(int num1,int num2){
        return num1-num2;
              }
      static double multiply(double num1,double num2){
         return num1*num2;
           }   
      static double divide(double num1,double num2){
         return num1/num2;
      }

    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.println("Enter first number:");
        int num1=input.nextInt();

        System.out.println("Enter second number:");
        int num2=input.nextInt();
int result1=add(num1,num2);
int result2=subtract(num1,num2);
double result3=multiply(num1,num2);
double result4=divide(num1,num2);
System.out.println("sum: "+ result1);
System.out.println("difference: "+ result2);
System.out.println("product: "+ result3);
System.out.println("quotient: "+ result4);

    }
}