import java.util.ArrayList;
import java.util.HashSet;
public class Duplicateremove{
    public static void main(String[]args){
        ArrayList<Integer>a=new ArrayList<>();
        a.add(101);
        a.add(102);
        a.add(85);
        a.add(74);
        a.add(101);

        System.out.println("=================>"+a);

        HashSet<Integer>hs=new HashSet<>(a);

        System.out.println("================>"+hs);

    }
}