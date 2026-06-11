import java.util.LinkedHashSet;
import java.util.Iterator;
public class MergeLinked{
    public static void main(String[] args){
        LinkedHashSet<Integer> ls=new LinkedHashSet<>();
        ls.add(10);
        ls.add(20);
        ls.add(100);
        ls.add(10);

        System.out.println(ls);

        LinkedHashSet<Integer> ll=new LinkedHashSet<>();

        ll.add(30);
        ll.add(40);
        ll.add(50);
        
        System.out.println(ll);
        ls.addAll(ll);

        System.out.println("Merge List"+ls);

        Iterator<Integer> itr=ls.iterator();

        if(itr.hasNext()){
            System.out.println("First Element "+itr.next());
        }
           
    }

}