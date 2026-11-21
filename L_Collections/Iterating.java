// Iterating collections using for-each loop to go through the items one by one.
import java.util.ArrayList;
public class Iterating{
    public static void main(String[] args){
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("C#");
        list.add("JavaScript");
        System.out.println("-----LISTS-----");
        System.out.println(list);
        for(String lists:list){
            System.out.println(lists);
        }
    }
}