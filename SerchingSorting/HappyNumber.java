package SerchingSorting;
import java.util.*;

public class HappyNumber {
    
    public static void main(String[] args) {
        int num ,rem , ans=0;

    Scanner sc = new Scanner(System.in);
    num=sc.nextInt();


        while(num>0){
                rem=num%10;
                ans = ans + (rem*rem);
                num=num/10;
                
        }
        while(ans>0){
            rem=ans%10;
            ans = ans + (rem*rem);
            ans=ans/10;
        }
    
        if(ans==1){
            System.out.println("Happy Number");
        }
        else{
            System.out.println("Not happy number");
        }
    }
}
