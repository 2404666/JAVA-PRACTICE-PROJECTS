public class E_Using_OR_With_IF{
    public static void main(String[]args){
        int age=18;
        boolean isCitizen=true;
        if (age>=18 || isCitizen){
            System.out.println("He is allowed to vote!");
        }else{
            System.out.println("He is not allowed to vote!");
        }
    }
}