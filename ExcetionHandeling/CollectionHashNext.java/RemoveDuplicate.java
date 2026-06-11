import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
public class RemoveDuplicate{
    public static void main(String[] args){

        ArrayList<Integer> ls=new ArrayList<>(Arrays.asList(1, 5, 2, 1, 5, 2, 3, 7));

        Set<Integer>s=new HashSet<>(ls);

        System.out.println(s);

    }
}