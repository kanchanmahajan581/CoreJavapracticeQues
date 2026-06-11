import java.util.HashMap;
public class CountFresen{
    public static void main(String[]args){

        String str="Hello World Hello";
        String[]words=str.split(" ");

        HashMap<String , Integer>hm=new HashMap<>();
        for(String word : words){
            hm.put(word , hm.getOrDefault(word , 0)+1);
        }

        System.out.println(hm);

    }
}