import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
public class Employeearray{
    public static void main(String[] args){

            // List<Integer> ls=new ArrayList<>();
            // ls.add(10);
            // ls.add(12);
            // ls.add(15);
            // ls.add(20);
            // ls.add(40);
            // System.out.print("5 Elemets"+ls);

            List<String> ls=new ArrayList<>();
            ls.add("Apple");
            ls.add("Orange");
            ls.add("Grapes");
            ls.add("Mango");

            Iterator<String> it=ls.iterator();
            while(it.hasNext()){
                System.out.println(it.next());
            }

            for(String fruit : ls){
                System.out.println(fruit);
            }
           

    }


}