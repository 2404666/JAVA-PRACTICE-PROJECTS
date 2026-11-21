// A string is a sequence of characters.
public class A_String{
    public static void main(String[] args){
        // String concatenation
        String password="java123";
        String firstname="Vincent";
        String middlename="Vincent";
        String lastname="Adedzashie";
        String fullname= firstname+lastname;
        System.out.println("My name is " +fullname);
        // Using length() in String:the naumber of characters that are in the text.
        System.out.print(fullname.length());
        //using charat() in String
       System.out.println(fullname.charAt(2));
       // Using equals() in String
       System.out.println(firstname.equals(middlename));
       // Using touppercase()
       System.out.println(fullname.toUpperCase());
       // Using toLowerCase()
       System.out.println(fullname.toLowerCase());
       // SubString()
       System.out.println(fullname.substring(0,5));
       System.out.println(fullname.substring(5));
      // Using String and if
       if(password.equals("java123")){
        System.out.println("Login successful");
       } else{
        System.out.println("Wrong password");
       }
     // String Arrays
     String[] names ={"Ama","Kofi","Yaw","Afia"};
     for(int i=0;i<names.length;i++){
        System.out.println(names[i]);
     }
    // endsWith() in String;





    
    }
}