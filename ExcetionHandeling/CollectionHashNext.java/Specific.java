import java.util.HashSet;
import java.util.Set;
public class Specific{

    public static void main(String[] args){
        Set<Integer>s=new HashSet<>();
        s.add(10);
        s.add(20);
        s.add(30);
        s.add(40);

        int value=30;

        if(s.contains(value))
        {
            System.out.println(value+"Exist");
        }
        else{
            System.out.println("This is not Exist");
        }
    }

}