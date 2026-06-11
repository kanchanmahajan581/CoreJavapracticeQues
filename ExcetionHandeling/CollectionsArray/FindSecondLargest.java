import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class FindSecondLargest{
    public static void main(String[] args){
        List<Integer> ls=new ArrayList<>(Arrays.asList(1,5,6,8,9,45,4,3));
        int largest =Integer.MIN_VALUE;
        int seclargest=Integer.MIN_VALUE;

        for(int num : ls){
            if(num> largest){
                seclargest=largest;
                largest=num;
            }else if(num> seclargest && num !=largest){
                seclargest= num;
            }
        }
        System.out.println("Second Largest"+seclargest);   


    }
}