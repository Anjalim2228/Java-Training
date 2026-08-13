package Collection;
import java.lang.reflect.Type;
import java.util.*;

//Using set duplicate is removed
public class ArrayList1 {

    public static void main(String[] args) {
        int a[]={23,45,67,89,11};

        ArrayList al = new ArrayList<>();

        for(int i=0;i<a.length;i++){
            al.add(a[i]);
        }
        al.add(12);
        al.add(32);

        Iterator il = al.iterator();
        while(il.hasNext()){
            System.out.print(il.next()+" ");
        }
        System.out.println();
        String ex="java is easy java is fun";

        HashMap hm = new HashMap<>();
        System.out.println("hi"+hm.values());
        System.out.println();
        System.out.println(ex.contains("java"));
        for(int i=0;i<ex.length();i++){

        }
        System.out.println(ex);
        
    }
}
