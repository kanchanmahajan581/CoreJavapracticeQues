import java.util.LinkedHashMap;
import java.util.HashMap;
public class CompareOutput{
    public static void main(String[] args){

        HashMap<Integer, String> hm=new HashMap<>();
        hm.put(101, "A");
        hm.put(102,"B");
        hm.put(103,"C");

        System.out.println("Hashmap"+ hm);

        LinkedHashMap<Integer, String>lm=new LinkedHashMap<>();

        lm.put(104,"A");
        lm.put(105,"B");
        lm.put(106,"C");

        System.out.println("LinkedHashMap"+lm);

    }
}