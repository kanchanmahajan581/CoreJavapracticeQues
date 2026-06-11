import java.util.Vector;
import java.util.Enumeration;
public class Iteratorvector{
    public static void main(String[] args){

        Vector<String> v=new Vector<>();
        v.add("Java");
        v.add("Python");
        v.add("C#");
        v.add("Springboot");

        Enumeration<String> elements=v.elements();

        while(elements.hasMoreElements()){
            System.out.println(elements.nextElement());
        }

       
    }
}