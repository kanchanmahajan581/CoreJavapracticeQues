import java.util.Vector;
import java.util.Collections;
public class Sortalpha{
    public static void main(String[] args){

        Vector<String> v= new Vector<>();
        v.add("Mango");
        v.add("Banana");
        v.add("Apple");
        v.add("Grapes");

        Collections.sort(v);

        System.out.println(v);

    }
}