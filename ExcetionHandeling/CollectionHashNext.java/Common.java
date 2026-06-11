import java.util.HashSet;
public class Common{
    public static void main(String[] args){
        HashSet<Integer> s=new HashSet<>();
        s.add(10);
        s.add(20);
        s.add(30);

        HashSet<Integer> h=new HashSet<>();
        h.add(40);
        h.add(20);
        h.add(60);
        h.add(30);

        s.retainAll(h);

        System.out.println("-------------->"+s);
    }

}