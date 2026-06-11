import java.util.List;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Iterator;
public class LinkedListExample{
    public static void main(String[] args){

        List<Integer> ls=new LinkedList<>(Arrays.asList(23,56,85,95));

        ls.addFirst(12);
        ls.addLast(80);
        System.out.println(ls);

        for(Integer num : ls){
            System.out.println(num);
        }

        System.out.println("==============================?");

        Iterator<Integer> it=ls.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}