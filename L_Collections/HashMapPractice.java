// HashMap `stores the data iin key and value pair. NOTE: HashMap does not maintain the order of insertion and it accepts only one null key and multiple null values.`
import java.util.HashMap;
public class HashMapPractice{
    public static void main(String[] args){
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"Java");
        map.put(2,"Python");
        map.put(3,"C++");
        map.put(4,"C#");
        map.put(5,"JavaScript");
        map.put(1,"Java SE");
        System.out.println("-----CURRENT MAP-----");
        System.out.println(map);
        System.out.println(map.get(1));
        System.out.println(map.get(3));
        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("C#"));
        map.remove(4);
        System.out.println("----UPDATED MAP----");
        System.out.println(map);
        for(Integer maps:map.keySet()){
            System.out.println(maps);
            System.out.println(map.get(maps));
            for(String mapValues:map.values()){
                System.out.println(mapValues);
            }
        }
    }
}