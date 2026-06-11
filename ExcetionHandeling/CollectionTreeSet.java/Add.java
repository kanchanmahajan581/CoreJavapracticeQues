import java.util.TreeSet;
import java.util.Comparator;
public class Add{
    public static void main(String[] args){

        TreeSet<Integer>ts=new TreeSet<>();

        // TreeSet<Integer>ts=new TreeSet<>(Comparator.reverseOrder());
        ts.add(20);
        ts.add(50);
        ts.add(80);
        ts.add(10);

        System.out.println(ts);
        System.out.println(ts.first());
        System.out.println(ts.last());
        System.out.println(ts.tailSet(20,false));

    }
}