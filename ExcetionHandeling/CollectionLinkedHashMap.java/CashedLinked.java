import java.util.LinkedHashMap;
import java.util.Map;
public class CashedLinked<k , v>extends LinkedHashMap<k, v>{
    private final int capacity;

    public CashedLinked(int capacity){
        super(capacity, 0.75f , true);
        this.capacity=capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<k, v>eldest){
        return size()> capacity;
    }

    public static void main(String[] args){

        CashedLinked<Integer ,String>cache=new CashedLinked<>(3);
        cache.put(1, "Java");
        cache.put(2,"Pytgon");
        cache.put(3,"Spring");


        cache.put(4 , "Microservices");
        System.out.println(cache);

    }

       
    

}