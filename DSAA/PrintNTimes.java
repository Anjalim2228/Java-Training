package DSAA;
import java.util.*;

class Printing{
    public void NTimes(int i,int num){
        if(i<1){
           return ;
        }
         
        // System.out.println(i);Normal recurssion
        NTimes(i-1,num);
        System.out.println(i);//Backtracking

        
    }
    
   
}

public class PrintNTimes {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        Printing P =  new Printing();
        // P.NTimes(1,n); 1 to n
        // P.NTimes(n, n); n to 1
        P.NTimes(n, n); //n to 1

    }
    
}