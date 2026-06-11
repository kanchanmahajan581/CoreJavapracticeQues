import java.util.LinkedHashMap;
public class FindFirst{
    public static void main(String[] args){

        LinkedHashMap<Integer , String> map =new LinkedHashMap<>();
        map.put(1,"Java");
        map.put(2,"Python");
        map.put(3,"Spring");
        map.put(4,"HTML");
        Integer firstKey=map.keySet().iterator().next();
        System.out.println("First Inserted Key: " + firstKey);

    }
}