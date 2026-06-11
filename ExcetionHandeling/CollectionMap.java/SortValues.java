import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
public class SortValues{
    public static void main(String[] args){

        HashMap<String, Integer> map=new HashMap<>();
        map.put("A", 50);
        map.put("B",20);
        map.put("C",10);
        map.put("D",80);

        List<Map.Entry<String, Integer>> list=new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByValue());

        for(Map.Entry<String , Integer>entry : list){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
}