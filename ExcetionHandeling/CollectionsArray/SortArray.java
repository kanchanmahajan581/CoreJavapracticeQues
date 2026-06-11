import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
public class SortArray{
    public static void main(String[] args){

        List<Integer> ls=new ArrayList<>(Arrays.asList(52000, 92000, 82000, 27000));

        Collections.sort(ls);
        System.out.print(ls);
    }
}