import java.util.Vector;
import java.util.Arrays;
import java.util.Iterator;

public class RemoveEven {

    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>(Arrays.asList(2, 5, 6, 9, 23, 50));

        System.out.println("Before: " + v);

        Iterator<Integer> itr = v.iterator();

        while (itr.hasNext()) {
            Integer num = itr.next();

            if (num % 2 == 0) {
                itr.remove();
            }
        }

        System.out.println("After: " + v);
    }
}