import java.util.ArrayList;
import java.util.HashSet;
public class ConvertArray{
    public static void main(String[] args){

        HashSet<Integer> s=new HashSet<>();

        s.add(10);
        s.add(20);
        s.add(30);
        s.add(10);
        s.add(50);

        System.out.println("HashSet"+s);

        ArrayList<Integer> a=new ArrayList<>(s);
        System.out.println(a);

    }
}