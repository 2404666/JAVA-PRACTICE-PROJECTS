public class D_Nested_IF{
    public static void main(String[]args){
        int age=18;
        boolean isCitizen=true;
        if (age>=18){
            if (isCitizen){
                System.out.println("He is allowed to vote!");
            }else{
                System.out.println("He is not a citizen!");
            }
        }else{
            System.out.println("Arrest him or her!");
        }
    }
}