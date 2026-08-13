package Basics;
import java.util.*;
public class PrimeNo {
    public static void main(String[] args) {
        int n , count=0;
        Scanner a = new Scanner(System.in);
        n = a.nextInt();

        for(int i=1;i<n;i++){
        if(n%i==0){
            count ++;
        }}

         if(count==1){
            System.out.println("prime");
        }
        else {
            System.out.println("not prime");
        }
        
        
    }
}
