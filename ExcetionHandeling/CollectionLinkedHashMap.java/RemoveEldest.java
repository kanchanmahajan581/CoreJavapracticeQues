import java.util.LinkedHashMap;
import java.util.Map;
public class RemoveEldest{

    public static void main(String[] args)
    {
        LinkedHashMap<Integer, String>map=new LinkedHashMap<>();{

        @Override
        protected boolean removeEldestEntry(Map.Entry<Integer, String>eldest){
            return size() >3;
        }
    };
    map.put(1,"A");
    map.put(2,"B");
    map.put(3,"C");
    map.put(4,"D");

    System.out.println("==========>"+map);

}

}