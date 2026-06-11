import java.util.List;
import java.util.LinkedList;
import java.util.Arrays;

public class FindnElement {
    public static void main(String[] args) {

        List<Integer> ls = new LinkedList<>(Arrays.asList(12, 45, 63, 85, 79));

        int sizeLs = ls.size();

        System.out.println("Last index: " + (sizeLs - 1));
        System.out.println("Size: " + sizeLs);

        // Print the last element
        System.out.println("Last element: " + ls.get(sizeLs - 1));
    }
}