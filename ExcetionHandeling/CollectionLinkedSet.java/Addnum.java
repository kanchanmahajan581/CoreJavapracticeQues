import java.util.LinkedHashSet;
import java.util.LinkedList;
public class Addnum{
    public static void main(String[] args) {

        LinkedHashSet<Integer> l=new LinkedHashSet<>();

        l.add(101);
        l.add(105);
        l.add(103);
        l.add(104);
        System.out.println("=============>"+l);

        LinkedList<Integer> ll=new LinkedList<>(l);

        System.out.println(ll);

        
    }
}