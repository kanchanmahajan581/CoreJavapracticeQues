import java.util.TreeMap;
public class Decending{
    public static void main(String[] args){
        TreeMap<Integer , String>t=new TreeMap<>();
        t.put(112,"Java");
        t.put(110,"Spring");
        t.put(130,"HTML");

        System.out.println("==============>"+t.descendingKeySet());

        for(Integer key : t.descendingKeySet()){
            System.out.println(key);
        }

    }
}