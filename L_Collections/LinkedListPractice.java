// LinkedList is a collection which can contain many objects of the same type and can frequently add and remove objects from the beginning and the last.
import java.util.LinkedList;
public class LinkedListPractice{
    public static void main(String[] args){
        LinkedList<int> list =new LinkedList<>();
        list.add(12);
        list.add(13);
        list.add(14);
        list.add(15);
        list.addFirst(5);
        list.addLast(50);
        System.out.println("-----LISTS-----");
        System.out.println(list);
        System.out.println(list.get(0));
        System.out.println(list.get(5));
        list.removeFirst();
        list.removeLast();
        System.out.println("----UPDATED LIST----");
        System.out.println(list);
       for(int lists:list){
        System.out.println(lists);
       }
    }
}