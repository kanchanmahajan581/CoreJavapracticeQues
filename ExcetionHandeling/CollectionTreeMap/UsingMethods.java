import java.util.TreeMap;
public class UsingMethods{
    public static void main(String[]args){
        TreeMap<Integer , String>map=new TreeMap<>();
        map.put(10,"A");
        map.put(20,"B");
        map.put(30,"C");
        map.put(40,"D");

        System.out.println("Floor kay"+map.floorKey(25));
        System.out.println("Ceiling Key"+map.ceilingKey(25));

    }
}