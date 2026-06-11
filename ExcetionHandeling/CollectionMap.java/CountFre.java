import java.util.HashMap;
public class CountFre{
    public static void main(String[] args){

        String str="Kanchan";

        HashMap<Character , Integer> hm=new HashMap<>();

        for(char ch: str.toCharArray()){
            hm.put(ch, hm.getOrDefault(ch , 0)+1);
        }
        System.out.print(hm);

    }
}