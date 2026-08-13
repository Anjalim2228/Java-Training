package Collection;
import java.util.*;
public class Frequencyy {
    public static void main(String[] args) {
        String str="java is easy java is fun";
        String a[]=str.split(" ");
        
        HashMap<String , Integer> hm = new HashMap<>();

        for(String word:a){
            if(hm.containsKey(word)){
                hm.put(word,hm.get(word)+1);
            }
            else {
                hm.put(word, 1);
            }
        }
        System.out.println(hm);

        
      


    }
}
