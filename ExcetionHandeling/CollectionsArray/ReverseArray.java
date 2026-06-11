import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

public class ReverseArray{
    public static void main(String[] args) {
        
        List<Integer> ls=new ArrayList<>(Arrays.asList(52, 23, 14, 100,85));
        // for(int i=ls.size()-1; i>=0; i--){
        //     System.out.println(ls.get(i)+" ");
        // }
        Collections.reverse(ls);
        System.out.println(ls);
        
    }
}