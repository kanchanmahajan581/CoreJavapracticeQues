import java.util.TreeMap;
import java.util.Comparator;
public class KeyCompartor{
    int id;
    String name;

    public KeyCompartor(int id , String name){
        this.id=id;
        this.name=name;
    }
    @Override
    public String toString(){
        return id+" "+name;

    }

}

public class EmployeeTest{
    public static void main(String[] args){
        TreeMap<Integer, String>map=new TreeMap<>(Comparator.comparingInt(e->e.id));
        map.put(new KeyCompator(102,"Amit"),"Developer");
        map.put(new KeyCompator(110,"Kanchan"),"Software Developre");

        for(KeyCompartor key:map.keySet()){
            System.out.println(key+" "+map.get(key));
        }
    }
}