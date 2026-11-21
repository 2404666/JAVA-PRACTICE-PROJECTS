// HashSet does not accept duplicate data and it does not maintain the order of insertion. It is a collection that contains no duplicate elements.
import java.util.Hashset;
public class HashSetPractice{
  public static void main(String[] args){
    HashSet<String> set = new HashSet<>();
    set.add("12");
    set.add("13");
    set.add("14");
    set.add("15");
    set.add("12");
    System.out.println("----CURRENT SET----");
    System.out.println(set);
    System.out.println(set.contains("12"));
    set.remove("12");
    System.out.println("----UPDATED SET----");
    System.out.println(set);
    System.out.println(set.size());
    for(String sets:set){
      System.out.println(sets);
    }
  }  
}