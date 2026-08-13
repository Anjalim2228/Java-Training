package SerchingSorting;
import java.util.*;

class Test{
    public void check(int a[]){
        int num,count=0;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        for(int i=0;i<a.length;i++){
            if(a[i]==num){
                count++;
            }
           }
            if(count==1){
                System.out.println("the number is found");
            } 
        else{
            System.out.println("the number is not found");
        }   }
}
public class LinearSearch {
    public static void main(String[] args) {
        int a[]={12,34,56,78,99,21};
        Test t= new Test();
        t.check(a);
    }
}
