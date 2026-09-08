public class B_Operators{
public static void main(String[]args){
    int a=10;
    int b=9;
    // ARITHMETIC OPERATORS
    System.out.println(a*b);
    System.out.println(a+b);
    System.out.println(a-b);
    System.out.println(a/b);
    System.out.println(a%b);
    // ASSIGNMENT OPERATORS
    System.out.println(a+=10);
    System.out.println(a-=121);
    System.out.println(a*=21);
    System.out.println(b/=2121);
    System.out.println(a<=b);
    System.out.println(b>=a);
    System.out.println(a<b);
    System.out.println(a>b);
    // LOGICAL OPERATORS
    System.out.println(a && b); // AND bOTH conditions are true then it will return true otherwise false
    System.out.println(a || b); // OR if any one condition is true then it will return true otherwise false
    System.out.println(!(a));  //  NOT it will return the opposite of the condition
    // INCREMENT
    a++;
    System.out.println(a);
    // DECREMENT
    b--;
    System.out.println(b);


} 
}

