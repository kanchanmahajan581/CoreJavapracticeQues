import java.util.LinkedList;
import java.util.ArrayList;
public class ConvertArratList{
    public static void main(String[] args){
        LinkedList<Integer> li = new LinkedList<>();
        li.add(10);
        li.add(20);
        li.add(30);
        li.add(40);

        // ArrayList<Integer> al=new ArrayList<>(li);

        // System.out.println("LinkedList"+li);
        // System.out.print("ArrayList"+al);

        ArrayList<Integer> al=new ArrayList<>();
        for(Integer num : li){
            al.add(num);

        }
        System.out.println(al);
    }
}