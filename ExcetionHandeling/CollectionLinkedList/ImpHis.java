import java.util.List;
import java.util.LinkedList;

public class ImpHis{
    public static void main(String[] args){
        List<String> his=new LinkedList<>();
        his.add("google.com");
        his.add("youtube.com");
        his.add("github.com");

        System.out.println("Browser History");
        for(String page : his){
            System.out.println(page);
        }
        System.out.println("current page"+his.getLast());

        

        System.out.println("\nAfter Back:");

        System.out.println("current page"+his.getLast());



    }
}