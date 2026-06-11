import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Arrays;
public class Duplicateremove{

    public static void main(String[] args){
        // Add Data


        // List<Integer> ls=new ArrayList<>();
        // ls.add(10);
        // ls.add(20);
        // ls.add(30);
        // ls.add(10);
        // ls.add(20);

        // Set<Integer> set=new LinkedHashSet<>(ls);
        // ls.clear();
        // ls.addAll(set);
        
        // All ready we have data

        // List<Integer>ls = new ArrayList<>(Arrays.asList(1,2,5,3,2,1));
        // Set<Integer>set=new LinkedHashSet<>(ls);
        // ls.addAll(set);
        // System.out.println("Remove Duplicate"+set);

        // String Array

        List<String> ls=new ArrayList<>(Arrays.asList("Apple" , "Banana" , "Orange" , "Apple"));
        Set<String> set=new LinkedHashSet<>(ls);        
        System.out.println("Remove Duplicate"+set);
    }
}