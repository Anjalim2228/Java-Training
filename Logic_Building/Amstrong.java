package Logic_Building;
import java.util.*;
public class Amstrong {
    public static void main(String[] args) {
        int num , rem , ans=0 ,count=0;
        Scanner a = new Scanner(System.in);
        num = a.nextInt();
        int original = num;

        while(num>0){
            rem=num%10;
            if(rem>0)
            {
                count++;
            }
            num=num/10;

        }
        System.out.println(count);

        while(num>0){
            rem = num%10;
            ans=ans+rem*count;
            num = num/10;

        }
        if(num==ans){
            System.out.println("Amstrong");
        }
        else{
            System.out.println("Not a Amstrong");
        }
    }
}
