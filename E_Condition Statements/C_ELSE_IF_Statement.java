public class C_ELSE_IF_Statement{
    public static void main(String[]args){
        int age=18;
        if (age>=18){
            System.out.println("He is allowed to vote!");
        }else if(age<18 && age>0){
            System.out.println("He is not allowed to vote!");
        }else{
            System.out.println("Invalid age!");
        }
    }
}