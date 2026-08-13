package Collection;
import java.security.KeyStore.Entry;
import java.util.*;

public class Duplicate {
    public static void main(String[] args) {
        HashMap hm = new HashMap<>();
        hm.put(2,true);
        hm.put(1,"anjali");
        hm.put(3, "Anjali");
        hm.put(4, 789);
        hm.put(5, "City");

        System.out.println(hm);
        hm.remove(1);
        System.out.println(hm);
        
        //Methods
        System.out.println(hm.get(1));
        System.out.println(hm.size());
        System.out.println(hm.keySet());
        System.out.println(hm.values());
        System.out.println(hm.entrySet());
        System.out.println(hm);
        
        // Set s1 = hm.entrySet();
        // while(s1.hasNext()){
        //     Map.Entry e1 = s1.next();
        //     el.getKey() && el.getValue();
        }
    }

